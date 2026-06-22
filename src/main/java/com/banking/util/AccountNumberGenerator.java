package com.banking.util;

import java.util.Random;

public class AccountNumberGenerator {

    private AccountNumberGenerator() {}

    public static String generateAccountNumber() {

        Random random = new Random();

        return "SB"
                + (100000
                + random.nextInt(900000));
    }
}