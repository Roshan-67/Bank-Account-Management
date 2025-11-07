package com.roshan.atm;

import java.sql.*;

public class AccountDAO {
    private static final int DEFAULT_ACCOUNT_ID = 1;

    public double getBalance() {
        String sql = "SELECT balance FROM accounts WHERE id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, DEFAULT_ACCOUNT_ID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
                else throw new RuntimeException("Account not found.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        String sql = "UPDATE accounts SET balance = balance + ? WHERE id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setInt(2, DEFAULT_ACCOUNT_ID);
            if (ps.executeUpdate() != 1) throw new RuntimeException("Deposit failed.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        String query = "SELECT balance FROM accounts WHERE id=? FOR UPDATE";
        String update = "UPDATE accounts SET balance = balance - ? WHERE id=?";
        try (Connection con = DB.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement psQ = con.prepareStatement(query)) {
                psQ.setInt(1, DEFAULT_ACCOUNT_ID);
                try (ResultSet rs = psQ.executeQuery()) {
                    if (!rs.next()) throw new RuntimeException("Account not found.");
                    double bal = rs.getDouble(1);
                    if (bal < amount) {
                        con.rollback();
                        return false;
                    }
                }
            }
            try (PreparedStatement psU = con.prepareStatement(update)) {
                psU.setDouble(1, amount);
                psU.setInt(2, DEFAULT_ACCOUNT_ID);
                psU.executeUpdate();
            }
            con.commit();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
