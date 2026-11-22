package edu.cwi.data;

import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;

public interface AccountMapper {

        @Select("""
                        SELECT account_id AS accountId,
                               user_id AS userId,
                               account_type AS accountType,
                               balance
                        FROM accounts
                        """)
        List<Account> getAllAccounts();

        @Select("""
                        SELECT account_id AS accountId,
                               user_id AS userId,
                               account_type AS accountType,
                               balance
                        FROM accounts
                        WHERE account_id = #{accountId}
                        """)
        Account getById(int accountId);

        @Select("""
                        SELECT account_id AS accountId,
                               user_id AS userId,
                               account_type AS accountType,
                               balance
                        FROM accounts
                        WHERE user_id = #{userId}
                        """)
        List<Account> getByUserId(int userId);

        @Insert("""
                        INSERT INTO accounts
                        (user_id, account_type, balance)
                        VALUES
                        (#{userId}, #{accountType}, #{balance})
                        """)
        @Options(useGeneratedKeys = true, keyProperty = "accountId")
        int insert(Account account);

        @Update("""
                        UPDATE accounts
                        SET user_id = #{userId},
                            account_type = #{accountType},
                            balance = #{balance}
                        WHERE account_id = #{accountId}
                        """)
        int update(Account account);

        @Delete("""
                        DELETE FROM accounts
                        WHERE account_id = #{accountId}
                        """)
        int delete(int accountId);

        @Update("""
                        UPDATE accounts
                        SET balance = balance + #{amount}
                        WHERE account_id = #{accountId}
                        """)
        int deposit(
                        @Param("accountId") int accountId,
                        @Param("amount") BigDecimal amount);

        @Update("""
                        UPDATE accounts
                        SET balance = balance - #{amount}
                        WHERE account_id = #{accountId}
                        AND balance >= #{amount}
                        """)
        int withdraw(
                        @Param("accountId") int accountId,
                        @Param("amount") BigDecimal amount);
}
