package util;

public class CryptoUtils {
    public static String encrypt(String input, String key) {
        int shift = key.length() % 26;
        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            result.append((char)(c + shift));
        }
        return result.toString();
    }

    public static String decrypt(String input, String key) {
        int shift = key.length() % 26;
        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            result.append((char)(c - shift));
        }
        return result.toString();
    }
}
