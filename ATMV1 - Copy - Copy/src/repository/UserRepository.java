package repository;

import model.User;
import model.Technician;
import model.Account;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserRepository {
    private static final String FILE_PATH = "src/Resources/accounts.json";

    public List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try {
            String content = readFile();
            List<String> entries = parseJsonArray(content);
            for (String entry : entries) {
                String normalized = entry.replaceAll("\\s+", "");
                if (normalized.contains("\"role\":\"USER\"")) {
                    String username = extractField(entry, "username");
                    String password = extractField(entry, "password");
                    String balanceStr = extractField(entry, "balance");
                    double balance = Double.parseDouble(balanceStr);
                    Account account = new Account(username, balance);
                    users.add(new User(username, password, account));
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load users: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
        return users;
    }

    public List<Technician> loadTechnicians() {
        List<Technician> techs = new ArrayList<>();
        try {
            String content = readFile();
            List<String> entries = parseJsonArray(content);
            for (String entry : entries) {
                String normalized = entry.replaceAll("\\s+", "");
                if (normalized.contains("\"role\":\"TECHNICIAN\"")) {
                    String username = extractField(entry, "username");
                    String password = extractField(entry, "password");
                    techs.add(new Technician(username, password));
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load technicians: " + e.getMessage());
        }
        return techs;
    }

    public void saveAccounts(List<User> changedUsers) {
        try {
            String content = readFile();
            List<String> entries = parseJsonArray(content);
            List<String> updated = new ArrayList<>();

            // Update existing users
            for (String entry : entries) {
                boolean found = false;
                for (User u : changedUsers) {
                    if (entry.contains("\"username\":\"" + u.getUsername() + "\"")) {
                        updated.add(userToJson(u));
                        found = true;
                        break;
                    }
                }
                String normalized = entry.replaceAll("\\s+", "");
                if (!found && !normalized.contains("\"role\":\"USER\"")) {
                    updated.add(entry);
                }
            }

            // Add new users
            for (User u : changedUsers) {
                boolean exists = false;
                for (String entry : entries) {
                    if (entry.contains("\"username\":\"" + u.getUsername() + "\"")) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    updated.add(userToJson(u));
                }
            }

            // Preserve technicians
            for (String entry : entries) {
                String normalized = entry.replaceAll("\\s+", "");
                if (normalized.contains("\"role\":\"TECHNICIAN\"")) {
                    boolean alreadyAdded = false;
                    for (String u : updated) {
                        if (u.equals(entry)) {
                            alreadyAdded = true;
                            break;
                        }
                    }
                    if (!alreadyAdded) {
                        updated.add(entry);
                    }
                }
            }

            writeFile(buildJsonArray(updated));
        } catch (IOException e) {
            System.out.println("Failed to save accounts: " + e.getMessage());
        }
    }

    private String readFile() throws IOException {
        StringBuilder sb = new StringBuilder();
        try (FileReader reader = new FileReader(FILE_PATH); Scanner scanner = new Scanner(reader)) {
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine()).append("\n");
            }
        }
        return sb.toString();
    }

    private void writeFile(String content) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(content);
        }
    }

    private List<String> parseJsonArray(String json) {
        List<String> entries = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        int braceCount = 0;
        boolean inString = false;
        
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                inString = !inString;
            }
            if (!inString) {
                if (c == '{') {
                    braceCount++;
                    current.append(c);
                } else if (c == '}') {
                    braceCount--;
                    current.append(c);
                    if (braceCount == 0 && current.length() > 0) {
                        entries.add(current.toString().trim());
                        current = new StringBuilder();
                    }
                } else if (braceCount > 0) {
                    current.append(c);
                }
            } else if (braceCount > 0) {
                current.append(c);
            }
        }
        return entries;
    }

    private String extractField(String json, String field) {
        String key = "\"" + field + "\":";
        int start = json.indexOf(key);
        if (start == -1) return "";
        
        start += key.length();
        while (start < json.length() && Character.isWhitespace(json.charAt(start))) start++;
        
        if (json.charAt(start) == '"') {
            start++;
            int end = start;
            while (end < json.length() && json.charAt(end) != '"') end++;
            return json.substring(start, end);
        } else {
            int end = start;
            while (end < json.length() && json.charAt(end) != ',' && json.charAt(end) != '}') end++;
            return json.substring(start, end).trim();
        }
    }

    private String userToJson(User u) {
        return "{\"username\":\"" + u.getUsername() + "\",\"password\":\"" + u.getPassword() 
               + "\",\"role\":\"USER\",\"balance\":" + u.getAccount().getBalance() + "}";
    }

    private String buildJsonArray(List<String> entries) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < entries.size(); i++) {
            sb.append("  ").append(entries.get(i));
            if (i < entries.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}