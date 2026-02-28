package com.atm;

import java.sql.*;

public class ATMService {

    public void createAccount(int accNo, String name, int pin, double balance) {

        String sql = "INSERT INTO accounts(accountNumber,name,pin,balance) VALUES(?,?,?,?)";

        try (Connection conn = DBConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, accNo);
            pstmt.setString(2, name);
            pstmt.setInt(3, pin);
            pstmt.setDouble(4, balance);

            pstmt.executeUpdate();
            System.out.println("Account Created Successfully!");

        } catch (Exception e) {
            System.out.println("Account already exists!");
        }
    }

    public Account login(int accNo, int pin) {

        String sql = "SELECT * FROM accounts WHERE accountNumber=?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, accNo);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                if (rs.getInt("pin") == pin) {

                    return new Account(
                            rs.getInt("accountNumber"),
                            rs.getString("name"),
                            rs.getInt("pin"),
                            rs.getDouble("balance")
                    );

                } else {
                    System.out.println("Wrong PIN!");
                }
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void checkBalance(Account acc) {
        System.out.println("Current Balance: ₹" + acc.getBalance());
    }

    public void deposit(Account acc, double amount) {

        String sql = "UPDATE accounts SET balance = balance + ? WHERE accountNumber=?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, amount);
            pstmt.setInt(2, acc.getAccountNumber());
            pstmt.executeUpdate();

            acc.setBalance(acc.getBalance() + amount);

            System.out.println("Deposit Successful!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void withdraw(Account acc, double amount) {

        if (amount > acc.getBalance()) {
            System.out.println("Insufficient Balance!");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance - ? WHERE accountNumber=?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, amount);
            pstmt.setInt(2, acc.getAccountNumber());
            pstmt.executeUpdate();

            acc.setBalance(acc.getBalance() - amount);

            System.out.println("Please collect your cash.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}