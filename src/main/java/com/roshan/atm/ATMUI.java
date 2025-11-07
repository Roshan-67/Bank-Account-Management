package com.roshan.atm;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class ATMUI extends JFrame {
    private final AccountDAO dao = new AccountDAO();
    private final NumberFormat currency = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    public ATMUI() {
        setTitle("ATM");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton checkBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        top.add(checkBtn); top.add(depositBtn); top.add(withdrawBtn);
        add(top, BorderLayout.NORTH);

        JPanel filler = new JPanel();
        filler.setPreferredSize(new Dimension(400,120));
        add(filler, BorderLayout.CENTER);

        checkBtn.addActionListener(e -> showBalance());
        depositBtn.addActionListener(e -> onDeposit());
        withdrawBtn.addActionListener(e -> onWithdraw());
    }

    private void showBalance() {
        try {
            double bal = dao.getBalance();
            JOptionPane.showMessageDialog(this, "Balance: " + currency.format(bal), "Message", JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDeposit() {
        String input = JOptionPane.showInputDialog(this, "Amount:");
        if (input == null) return;
        try {
            double amt = Double.parseDouble(input.trim());
            dao.deposit(amt);
            showBalance();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onWithdraw() {
        String input = JOptionPane.showInputDialog(this, "Amount:");
        if (input == null) return;
        try {
            double amt = Double.parseDouble(input.trim());
            boolean ok = dao.withdraw(amt);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Insufficient balance.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                showBalance();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
