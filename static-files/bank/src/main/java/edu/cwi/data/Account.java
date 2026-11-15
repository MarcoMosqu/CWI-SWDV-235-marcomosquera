package edu.cwi.data;

import java.math.BigDecimal;

public class Account {

    private int accountId;
    private int userId;
    private AccountType accountType;
    private BigDecimal balance;

    // Enum for account_type
    public enum AccountType {
        CHECKING,
        SAVINGS
    }

    // Default constructor
    public Account() {
    }

    // Constructor
    public Account(int accountId, int userId,
                   AccountType accountType, BigDecimal balance) {
        this.accountId = accountId;
        this.userId = userId;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Getters and setters

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}