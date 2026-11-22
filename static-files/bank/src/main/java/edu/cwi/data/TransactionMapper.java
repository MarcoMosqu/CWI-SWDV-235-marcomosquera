package edu.cwi.data;

import org.apache.ibatis.annotations.*;
import java.util.List;

public interface TransactionMapper {

        @Select("""
                        SELECT transaction_id AS transactionId,
                               account_id AS accountId,
                               transaction_type AS transactionType,
                               amount,
                               description,
                               created_at AS createdAt
                        FROM transactions
                        """)
        List<Transaction> getAllTransactions();

        @Select("""
                        SELECT transaction_id AS transactionId,
                               account_id AS accountId,
                               transaction_type AS transactionType,
                               amount,
                               description,
                               created_at AS createdAt
                        FROM transactions
                        WHERE transaction_id = #{transactionId}
                        """)
        Transaction getById(long transactionId);

        @Insert("""
                        INSERT INTO transactions
                        (account_id, transaction_type, amount, description, created_at)
                        VALUES
                        (#{accountId}, #{transactionType}, #{amount}, #{description}, #{createdAt})
                        """)
        @Options(useGeneratedKeys = true, keyProperty = "transactionId")
        int insert(Transaction transaction);

        @Update("""
                        UPDATE transactions
                        SET account_id = #{accountId},
                            transaction_type = #{transactionType},
                            amount = #{amount},
                            description = #{description},
                            created_at = #{createdAt}
                        WHERE transaction_id = #{transactionId}
                        """)
        int update(Transaction transaction);

        @Delete("""
                        DELETE FROM transactions
                        WHERE transaction_id = #{transactionId}
                        """)
        int delete(long transactionId);

        @Select("""
                            SELECT
                                t.transaction_id AS transactionId,
                                t.account_id AS accountId,
                                t.transaction_type AS transactionType,
                                t.amount,
                                t.description,
                                t.created_at AS createdAt
                            FROM transactions t
                            JOIN accounts a ON t.account_id = a.account_id
                            WHERE a.user_id = #{userId}
                            ORDER BY t.created_at DESC
                            LIMIT 5
                        """)
        List<Transaction> getRecentTransactionsByUserId(int userId);
}
