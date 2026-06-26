package util;

public final class TransactionIdGenerator {

    private static int counter = 1000;

    private TransactionIdGenerator() {
    }

    public static synchronized String generateId() {

        counter++;

        return "TXN" + counter;
    }
}