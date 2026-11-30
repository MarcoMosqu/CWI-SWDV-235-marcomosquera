@import java.util.List
@import edu.cwi.data.Account
@import edu.cwi.data.Transaction

@param String title
@param List<Account> accounts
@param List<Transaction> transactions

@template.jte.accountLayout(
    title = title,
    account = @`@template.jte.partials.userAccount(accounts)`,
    detail = @`@template.jte.partials.transactionsList(transactions)`
)