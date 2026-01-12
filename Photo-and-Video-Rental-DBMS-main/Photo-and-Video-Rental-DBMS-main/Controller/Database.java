package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private final String url = "jdbc:sqlite:rental_system.db";

    private Connection connection;
    private Statement statement;
    private boolean issue = false;

    public Database(String user, String password) throws ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");

        try {
            connection = DriverManager.getConnection(url);
            statement = connection.createStatement();
            statement.execute("PRAGMA foreign_keys = ON");

            issue = false;
            System.out.println("Connected to SQLite database!");
        } catch (SQLException e) {
            e.printStackTrace();
            issue = true;
        }
    }

    public boolean issueFound() {
        return issue;
    }

    public Statement getStatement() {
        return statement;
    }

   public void executeStatement(String query) {
    try {
        String trimmed = query.trim().toUpperCase();
        if (trimmed.startsWith("SELECT")) {
            ResultSet rs = this.statement.executeQuery(query);
            System.out.println("Query executed: " + query);
        } 

        else {
            int count = this.statement.executeUpdate(query);
            System.out.println("Statement executed: " + query +
                    " (rows affected: " + count + ")");
        }

        this.issue = false;

    } catch (SQLException s) {
        System.out.println("SQL ERROR: " + s.getMessage());
        this.issue = true;
    }
}

    public void close() {
        try {
            if (statement != null && !statement.isClosed()) statement.close();
            if (connection != null && !connection.isClosed()) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
