package edu.cwi;

import io.javalin.http.Context;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import edu.cwi.data.Account;
import edu.cwi.data.Transaction;
import edu.cwi.data.AccountMapper;
import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.TransactionMapper;
import io.javalin.http.UnauthorizedResponse;




public class AccountController {

    public static Map<String, Object> getAccountModel(Context ctx) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            throw new UnauthorizedResponse();
        }

        try (SqlSession session =
                     MyBatisConfig.getSqlSessionFactory().openSession()) {

            AccountMapper accountMapper =
                    session.getMapper(AccountMapper.class);

            TransactionMapper transactionMapper =
                    session.getMapper(TransactionMapper.class);

            UserMapper userMapper =
                    session.getMapper(UserMapper.class);

            List<Account> accounts =
                    accountMapper.getByUserId(userId);

            List<Transaction> transactions =
                    transactionMapper.getRecentTransactionsByUserId(userId);

            User user =
                    userMapper.getById(userId);

            return Map.of(
                    "title", "My Account",
                    "user", user,
                    "accounts", accounts,
                    "transactions", transactions
            );
        }
    }

    public static void renderAccount(Context ctx) {

        Map<String, Object> model = getAccountModel(ctx);

        ctx.render("jte/accountDashboard.jte", model);
    }

    public static void renderTransactions(Context ctx) {

        Map<String, Object> model = getAccountModel(ctx);

        ctx.render("jte/transactionsPage.jte", model);
    }
}

