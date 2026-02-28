package com.atm;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS accounts ("
                + "accountNumber INTEGER PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "pin INTEGER NOT NULL, "
                + "balance REAL NOT NULL"
                + ");";

        try (Connection conn = DBConnection.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table Ready!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}