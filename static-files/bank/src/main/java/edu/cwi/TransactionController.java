package edu.cwi;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;

import java.util.concurrent.ConcurrentHashMap;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.Account;
import edu.cwi.data.Transaction;
import edu.cwi.data.AccountMapper;
import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.TransactionMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import static j2html.TagCreator.*;

public class TransactionController implements CrudHandler {

        private final Map<String, String> transactions = new ConcurrentHashMap<>();
        private final UserAccount account;

        public TransactionController() {
                this.transactions.put("1", "Transaction 1");
                this.transactions.put("2", "Transaction 2");
                // Initialize the UserAccount object
                this.account = new UserAccount("94f6901f-cd0f-4c90-81dc-3601a071c077", "Alice Jones", AppRole.CUSTOMER,
                                750.00, Map.of("1", "Deposited $750.00"));
        }

        @Override
        public void getAll(Context ctx) {
                // Use ctx to render all transactions html
                ctx.render("jte/accountPage.jte",
                                Map.of(
                                                "title", "Account Transactions",
                                                "name", account.name(),
                                                "balance", account.formatBalance(),
                                                "transactions", account.transactions()));

        }

        @Override
        public void getOne(Context ctx, String resourceId) {

                String sourceId = ctx.pathParam("resourceId");
                String user = transactions.get(resourceId);

                if (user != null) {
                        // Use ctx to render transaction html
                        ctx.html(this.renderTransaction(sourceId, user));
                } else {
                        ctx.status(404).result("Transaction not found");
                }
        }

        @Override
        public void create(Context ctx) {

                try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

                        AccountMapper accountMapper = session.getMapper(AccountMapper.class);

                        TransactionMapper transactionMapper = session.getMapper(TransactionMapper.class);

                        // Get logged-in user
                        Integer userId = ctx.cookieStore().get("user-id");

                        if (userId == null) {
                                throw new UnauthorizedResponse();
                        }

                        // Find user's account
                        List<Account> accounts = accountMapper.getByUserId(userId);

                        if (accounts.isEmpty()) {
                                ctx.status(404).result("Account not found");
                                return;
                        }

                        Account account = accounts.get(0);

                        // Get form information
                        String type = ctx.formParam("transactionType");
                        String description = ctx.formParam("description");

                        BigDecimal amount = new BigDecimal(ctx.formParam("amount"));

                        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                                ctx.status(400).result("Amount must be greater than zero");
                                return;
                        }

                        // Convert String into enum
                        Transaction.TransactionType transactionType = Transaction.TransactionType.valueOf(type);

                        // Create transaction object
                        Transaction transaction = new Transaction(
                                        0,
                                        account.getAccountId(),
                                        transactionType,
                                        amount,
                                        description,
                                        LocalDateTime.now());

                        // Update account balance
                        int updatedRows;

                        switch (transactionType) {

                                case DEPOSIT:
                                        updatedRows = accountMapper.deposit(
                                                        account.getAccountId(), amount);
                                        break;

                                case WITHDRAWAL:
                                        updatedRows = accountMapper.withdraw(
                                                        account.getAccountId(), amount);
                                        break;

                                default:
                                        ctx.status(400).result(
                                                        "This transaction type is not supported yet");
                                        return;
                        }

                        // Check if balance was updated
                        if (updatedRows == 0) {
                                ctx.status(400).result(
                                                "Insufficient funds or account not found");
                                return;
                        }

                        // Insert transaction
                        transactionMapper.insert(transaction);

                        // Save both database operations
                        session.commit();

                        // Return to dashboard
                        ctx.redirect("/account");

                } catch (Exception e) {
                        e.printStackTrace();
                        ctx.status(500).result("Unable to process transaction");
                }
        }

        @Override
        public void update(Context ctx, String resourceId) {

                if (transactions.containsKey(resourceId)) {
                        String description = ctx.formParam("description");

                        transactions.put(resourceId, description);

                        ctx.redirect("/transactions");
                        // Use ctx to render all transactions html
                } else {
                        ctx.status(404).result("Transaction not found");
                }
        }

        @Override
        public void delete(Context ctx, String resourceId) {

                transactions.remove(resourceId);
                ctx.render("jte/accountPage.jte",
                                Map.of(
                                                "title", "Account Transactions",
                                                "name", account.name(),
                                                "balance", account.formatBalance(),
                                                "transactions", account.transactions()));

                // Use ctx to render all transactions html
        }

        private String renderTransaction(String resourceId, String user) {

                return html(
                                head(
                                                title("My Bank - Transaction Details"),
                                                link()
                                                                .withRel("stylesheet")
                                                                .withHref("https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css")),
                                body(
                                                div().withClass("container py-5")
                                                                .with(
                                                                                div().withClass("row justify-content-center")
                                                                                                .with(
                                                                                                                div().withClass("col-md-6")
                                                                                                                                .with(
                                                                                                                                                div().withClass("card shadow-sm")
                                                                                                                                                                .with(
                                                                                                                                                                                div().withClass("card-body p-4")
                                                                                                                                                                                                .with(
                                                                                                                                                                                                                h1("My Bank")
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "text-center mb-4"),

                                                                                                                                                                                                                h2("Transaction Details")
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "h4 mb-3"),

                                                                                                                                                                                                                div().withClass(
                                                                                                                                                                                                                                "mb-3")
                                                                                                                                                                                                                                .with(
                                                                                                                                                                                                                                                p("Source ID: "
                                                                                                                                                                                                                                                                + resourceId)
                                                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                                                "mb-2"),

                                                                                                                                                                                                                                                p("Transaction: "
                                                                                                                                                                                                                                                                + user)
                                                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                                                "mb-2")),

                                                                                                                                                                                                                a("Back to Account")
                                                                                                                                                                                                                                .withHref(
                                                                                                                                                                                                                                                "/account")
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "btn btn-outline-secondary w-100"))))))))
                                .render();

        }

        public String renderTransactionForm() {
                return html(
                                head(
                                                title("My Bank - Create Transaction"),
                                                link()
                                                                .withRel("stylesheet")
                                                                .withHref("https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css")),
                                body(
                                                div().withClass("container py-5")
                                                                .with(
                                                                                div().withClass("row justify-content-center")
                                                                                                .with(
                                                                                                                div().withClass("col-md-6")
                                                                                                                                .with(
                                                                                                                                                div().withClass("card shadow-sm")
                                                                                                                                                                .with(
                                                                                                                                                                                div().withClass("card-body p-4"),

                                                                                                                                                                                h2("Create Transaction")
                                                                                                                                                                                                .withClass("mb-4"),

                                                                                                                                                                                form()
                                                                                                                                                                                                .withAction("/transactions")
                                                                                                                                                                                                .withMethod("post")
                                                                                                                                                                                                .with(

                                                                                                                                                                                                                // Transaction
                                                                                                                                                                                                                // Type
                                                                                                                                                                                                                label("Transaction Type")
                                                                                                                                                                                                                                .withFor("transactionType")
                                                                                                                                                                                                                                .withClass("form-label"),

                                                                                                                                                                                                                select()
                                                                                                                                                                                                                                .withName("transactionType")
                                                                                                                                                                                                                                .withId("transactionType")
                                                                                                                                                                                                                                .withClass("form-select mb-3")
                                                                                                                                                                                                                                .attr("required",
                                                                                                                                                                                                                                                "required")
                                                                                                                                                                                                                                .with(
                                                                                                                                                                                                                                                option("Select transaction type")
                                                                                                                                                                                                                                                                .withValue("")
                                                                                                                                                                                                                                                                .attr("disabled",
                                                                                                                                                                                                                                                                                "disabled")
                                                                                                                                                                                                                                                                .attr("selected",
                                                                                                                                                                                                                                                                                "selected"),

                                                                                                                                                                                                                                                option("Deposit")
                                                                                                                                                                                                                                                                .withValue("DEPOSIT"),

                                                                                                                                                                                                                                                option("Withdrawal")
                                                                                                                                                                                                                                                                .withValue("WITHDRAWAL"),

                                                                                                                                                                                                                                                option("Transfer In")
                                                                                                                                                                                                                                                                .withValue("TRANSFER_IN"),

                                                                                                                                                                                                                                                option("Transfer Out")
                                                                                                                                                                                                                                                                .withValue("TRANSFER_OUT")),

                                                                                                                                                                                                                // Amount
                                                                                                                                                                                                                label("Amount")
                                                                                                                                                                                                                                .withFor("amount")
                                                                                                                                                                                                                                .withClass("form-label"),

                                                                                                                                                                                                                input()
                                                                                                                                                                                                                                .withType("number")
                                                                                                                                                                                                                                .withName("amount")
                                                                                                                                                                                                                                .withId("amount")
                                                                                                                                                                                                                                .withClass("form-control mb-3")
                                                                                                                                                                                                                                .attr("step", "0.01")
                                                                                                                                                                                                                                .attr("min", "0.01")
                                                                                                                                                                                                                                .attr("required",
                                                                                                                                                                                                                                                "required"),

                                                                                                                                                                                                                // Description
                                                                                                                                                                                                                label("Description")
                                                                                                                                                                                                                                .withFor("description")
                                                                                                                                                                                                                                .withClass("form-label"),

                                                                                                                                                                                                                input()
                                                                                                                                                                                                                                .withType("text")
                                                                                                                                                                                                                                .withName("description")
                                                                                                                                                                                                                                .withId("description")
                                                                                                                                                                                                                                .withClass("form-control mb-4")
                                                                                                                                                                                                                                .attr("placeholder",
                                                                                                                                                                                                                                                "Enter a description")
                                                                                                                                                                                                                                .attr("required",
                                                                                                                                                                                                                                                "required"),

                                                                                                                                                                                                                // Submit
                                                                                                                                                                                                                // button
                                                                                                                                                                                                                button("Create Transaction")
                                                                                                                                                                                                                                .withType("submit")
                                                                                                                                                                                                                                .withClass("btn btn-primary w-100")),

                                                                                                                                                                                // Cancel
                                                                                                                                                                                // button
                                                                                                                                                                                a("Cancel")
                                                                                                                                                                                                .withHref("/account")
                                                                                                                                                                                                .withClass("btn btn-outline-secondary w-100 mt-2")))))))
                                .render();
        }

        public String renderUpdateForm(String resourceId, String description) {
                return html(
                                head(
                                                title("My Bank - Update Transaction"),
                                                link()
                                                                .withRel("stylesheet")
                                                                .withHref("https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css")),
                                body(
                                                div().withClass("container py-5")
                                                                .with(
                                                                                div().withClass("row justify-content-center")
                                                                                                .with(
                                                                                                                div().withClass("col-md-6")
                                                                                                                                .with(
                                                                                                                                                div().withClass("card shadow-sm")
                                                                                                                                                                .with(
                                                                                                                                                                                div().withClass(
                                                                                                                                                                                                "card-body p-4"),
                                                                                                                                                                                h2("Update Transaction")
                                                                                                                                                                                                .withClass("mb-4"),
                                                                                                                                                                                form()
                                                                                                                                                                                                .withAction(
                                                                                                                                                                                                                "/transactions/"
                                                                                                                                                                                                                                + resourceId)
                                                                                                                                                                                                .withMethod("post")
                                                                                                                                                                                                .with(
                                                                                                                                                                                                                label("Description")
                                                                                                                                                                                                                                .withFor(
                                                                                                                                                                                                                                                "description")
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "form-label"),
                                                                                                                                                                                                                input()
                                                                                                                                                                                                                                .withType(
                                                                                                                                                                                                                                                "text")
                                                                                                                                                                                                                                .withName(
                                                                                                                                                                                                                                                "description")
                                                                                                                                                                                                                                .withId("description")
                                                                                                                                                                                                                                .withValue(
                                                                                                                                                                                                                                                description)
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "form-control mb-3")
                                                                                                                                                                                                                                .attr("required",
                                                                                                                                                                                                                                                "required"),
                                                                                                                                                                                                                button("Save Changes")
                                                                                                                                                                                                                                .withType(
                                                                                                                                                                                                                                                "submit")
                                                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                                                "btn btn-primary w-100")),
                                                                                                                                                                                a("Cancel")
                                                                                                                                                                                                .withHref(
                                                                                                                                                                                                                "/transactions")
                                                                                                                                                                                                .withClass(
                                                                                                                                                                                                                "btn btn-outline-secondary w-100 mt-2")))))))
                                .render();

        }

        public String getTransaction(String resourceId) {
                return transactions.get(resourceId);
        }

}
