package org.example;

import java.time.Instant;

public record Transactions(String transactionId, double amount, Instant timeStamp, TransactionType transactionType) {}
