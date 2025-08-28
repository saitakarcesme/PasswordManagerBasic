package util;

import model.PasswordEntry;
import java.io.*;
import java.util.*;

public class FileUtils {

    public static List<PasswordEntry> load(File file, String key) {
        List<PasswordEntry> entries = new ArrayList<>();
        if (!file.exists()) return entries;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String meta = reader.readLine(); // META
            String line;
            while ((line = reader.readLine()) != null) {
                String decrypted = CryptoUtils.decrypt(line, key);
                entries.add(PasswordEntry.fromCSV(decrypted));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return entries;
    }

    public static void save(List<PasswordEntry> entries, File file, String key) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("META:Last access " + new Date());
            for (PasswordEntry entry : entries) {
                String encrypted = CryptoUtils.encrypt(entry.toCSV(), key);
                writer.println(encrypted);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
