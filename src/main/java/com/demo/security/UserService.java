package com.example.demo;

import java.sql.*;
import java.util.*;

/**
 * Demo class with intentional security vulnerabilities
 * FOR TESTING PURPOSES ONLY - NAR Developer Tools Demo
 */
public class UserService {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "P@ssw0rd123!"; // VULNERABILITY: Hardcoded credentials

    private Connection conn;

    public UserService() throws SQLException {
        // VULNERABILITY: Connection not closed properly
        conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * VULNERABILITY: SQL Injection
     */
    public List<User> findUsersByName(String name) {
        List<User> users = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM users WHERE name = '" + name + "'"; // SQL INJECTION!
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                users.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage()); // BAD PRACTICE: Using System.out
        }
        return users;
    }

    /**
     * VULNERABILITY: Command Injection
     */
    public String executeSystemCommand(String filename) {
        try {
            String command = "ls -la " + filename; // COMMAND INJECTION!
            Process process = Runtime.getRuntime().exec(command);
            // Process not properly handled
            return "Command executed";
        } catch (Exception e) {
            e.printStackTrace(); // BAD PRACTICE: printStackTrace instead of logging
            return null;
        }
    }

    /**
     * VULNERABILITY: Weak random for security-sensitive operation
     */
    public String generatePasswordResetToken() {
        double random = Math.random(); // WEAK RANDOMNESS!
        return "TOKEN_" + (int)(random * 1000000);
    }

    /**
     * CODE SMELL: Method too long, high complexity
     */
    public boolean validateUser(User user) {
        if (user == null) {
            return false;
        }
        if (user.getName() == null || user.getName().isEmpty()) {
            return false;
        }
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            return false;
        }
        if (!user.getEmail().contains("@")) {
            return false;
        }
        if (user.getAge() < 18) {
            return false;
        }
        if (user.getAge() > 120) {
            return false;
        }
        if (user.getPassword() == null || user.getPassword().length() < 8) {
            return false;
        }
        if (!user.getPassword().matches(".*[A-Z].*")) {
            return false;
        }
        if (!user.getPassword().matches(".*[a-z].*")) {
            return false;
        }
        if (!user.getPassword().matches(".*[0-9].*")) {
            return false;
        }
        // ... and more validation logic
        return true;
    }

    /**
     * VULNERABILITY: Insecure deserialization
     */
    public Object deserializeObject(byte[] data) throws Exception {
        java.io.ObjectInputStream ois = new java.io.ObjectInputStream(
            new java.io.ByteArrayInputStream(data)
        );
        return ois.readObject(); // INSECURE DESERIALIZATION!
    }

    /**
     * Missing: No unit tests for this class!
     */
}

class User {
    private int id;
    private String name;
    private String email;
    private int age;
    private String password;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
