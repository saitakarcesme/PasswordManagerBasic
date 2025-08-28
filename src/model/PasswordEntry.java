package model;

public class PasswordEntry {
    private String name;
    private String website;
    private String category;
    private String password;
    private String location;
    private String timestamp;

    public PasswordEntry(String name, String website, String category, String password, String location, String timestamp) {
        this.name = name;
        this.website = website;
        this.category = category;
        this.password = password;
        this.location = location;
        this.timestamp = timestamp;
    }

    public String getName() {
        return name;
    }

    public String getWebsite() {
        return website;
    }

    public String getCategory() {
        return category;
    }

    public String getPassword() {
        return password;
    }

    public String getLocation() {
        return location;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String toCSV() {
        return name + "," + website + "," + category + "," + password + "," + location + "," + timestamp;
    }

    public static PasswordEntry fromCSV(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length == 6) {
            return new PasswordEntry(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
        }
        return new PasswordEntry("?", "?", "?", "?", "?", "??");
    }
}
