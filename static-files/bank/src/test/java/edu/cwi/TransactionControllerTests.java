package edu.cwi;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import edu.cwi.data.Transaction;
import edu.cwi.data.Transaction.TransactionType;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(OrderAnnotation.class)
class TransactionControllerTests {

    Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            path("/transactions", () -> {
                crud("/{id}", new TransactionController());
            });
        });
    });

    @Test
    @Order(1)
    void get_transaction_returns_200() {

        JavalinTest.test(app, (server, client) -> {

            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());

            var response = client.get("/transactions/1", request -> {
                request.header("Accept", "application/json");
            });

            String responseBody = response.body().string();

            Transaction transaction = mapper.readValue(responseBody, Transaction.class);

            assertEquals(200, response.code());
            assertNotNull(transaction);
            assertEquals(TransactionType.DEPOSIT,
                    transaction.getTransactionType());
            assertEquals(new BigDecimal("5.00"),
                    transaction.getAmount());
        });
    }
}