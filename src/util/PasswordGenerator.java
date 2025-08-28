package util;

import java.util.Random;

public class PasswordGenerator {

    public static String generate(boolean useLetters, boolean useDigits, boolean useSymbols, int length) {
        String letters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";
        String symbols = "!@#$%^&*()-_=+[]{}<>?/";

        StringBuilder pool = new StringBuilder();
        if (useLetters) pool.append(letters);
        if (useDigits) pool.append(digits);
        if (useSymbols) pool.append(symbols);

        if (pool.length() == 0) {
            throw new IllegalArgumentException("Select at least one character type.");
        }

        Random rand = new Random();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(pool.charAt(rand.nextInt(pool.length())));
        }

        return password.toString();
    }
}
