package com.parking.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PaymentPage extends JFrame implements ActionListener {
    private Container container;
    private JLabel titleLabel;
    private JLabel cardNoLabel, expiryLabel, cvvLabel, nameLabel, amountLabel;
    private JTextField cardNoField, expiryField, nameField, amountField;
    private JPasswordField cvvField;
    private JButton payButton, cancelButton;
    private JLabel msgLabel;

    public PaymentPage(String userName, double amountDue) {
        setTitle("Make Payment");
        setBounds(400, 150, 500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        container = getContentPane();
        container.setLayout(null);
        // Match background with dashboard (light green)
        container.setBackground(new Color(204, 255, 204));

        // Title
        titleLabel = new JLabel("Payment Details");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBounds(160, 20, 200, 30);
        container.add(titleLabel);

        // Name
        nameLabel = new JLabel("Name on Card:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        nameLabel.setBounds(60, 80, 120, 25);
        container.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(200, 80, 200, 25);
        container.add(nameField);

        // Card Number
        cardNoLabel = new JLabel("Card Number:");
        cardNoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        cardNoLabel.setBounds(60, 120, 120, 25);
        container.add(cardNoLabel);

        cardNoField = new JTextField();
        cardNoField.setBounds(200, 120, 200, 25);
        container.add(cardNoField);

        // Expiry (MM/YY)
        expiryLabel = new JLabel("Expiry (MM/YY):");
        expiryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        expiryLabel.setBounds(60, 160, 120, 25);
        container.add(expiryLabel);

        expiryField = new JTextField();
        expiryField.setBounds(200, 160, 80, 25);
        container.add(expiryField);

        // CVV
        cvvLabel = new JLabel("CVV:");
        cvvLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        cvvLabel.setBounds(60, 200, 120, 25);
        container.add(cvvLabel);

        cvvField = new JPasswordField();
        cvvField.setBounds(200, 200, 80, 25);
        container.add(cvvField);

        // Amount (read-only)
        amountLabel = new JLabel("Amount (₹):");
        amountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        amountLabel.setBounds(60, 240, 120, 25);
        container.add(amountLabel);

        amountField = new JTextField(String.format("%.2f", amountDue));
        amountField.setBounds(200, 240, 120, 25);
        amountField.setEditable(false);
        container.add(amountField);

        // Buttons
        payButton = new JButton("Pay");
        payButton.setBounds(120, 300, 100, 30);
        payButton.setBackground(new Color(34, 139, 34));
        payButton.setForeground(Color.WHITE);
        payButton.setFocusPainted(false);
        payButton.addActionListener(this);
        container.add(payButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(260, 300, 100, 30);
        cancelButton.setBackground(new Color(220, 20, 60));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(this);
        container.add(cancelButton);

        // Message
        msgLabel = new JLabel("");
        msgLabel.setFont(new Font("Arial", Font.BOLD, 13));
        msgLabel.setForeground(Color.RED);
        msgLabel.setBounds(100, 340, 300, 25);
        container.add(msgLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == payButton) {
            String name = nameField.getText().trim();
            String cardNo = cardNoField.getText().trim();
            String expiry = expiryField.getText().trim();
            String cvv = new String(cvvField.getPassword()).trim();
            String amtStr = amountField.getText();

            // Basic validation
            if (name.isEmpty() || cardNo.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) {
                msgLabel.setText("Please fill all fields.");
                return;
            }

            if (!cardNo.matches("\\d{16}")) {
                msgLabel.setText("Card number must be 16 digits.");
                return;
            }

            if (!expiry.matches("(0[1-9]|1[0-2])\\/\\d{2}")) {
                msgLabel.setText("Expiry must be MM/YY.");
                return;
            }

            if (!cvv.matches("\\d{3}")) {
                msgLabel.setText("CVV must be 3 digits.");
                return;
            }

            // Simulate payment processing
            boolean success = processPayment(name, cardNo, expiry, cvv, Double.parseDouble(amtStr));
            if (success) {
                msgLabel.setForeground(new Color(34, 139, 34));
                msgLabel.setText("Payment successful!");
                JOptionPane.showMessageDialog(this, "Payment successful. Thank you!");
                dispose();
                // Example: After payment, navigate to receipt/dashboard
                // new ReceiptPage(...);
            } else {
                msgLabel.setForeground(Color.RED);
                msgLabel.setText("Payment failed. Try again.");
            }

        } else if (e.getSource() == cancelButton) {
            // Close this payment window
            dispose();
        }
    }

    // This method can be linked to backend or payment gateway logic later
    private boolean processPayment(String name, String cardNo,
                                   String expiry, String cvv, double amount) {
        // For now, just dummy logic: always succeed if card number not all zeros
        return !cardNo.equals("0000000000000000");
    }

    // For testing
    public static void main(String[] args) {
        new PaymentPage("Test User", 500.00);
    }
}
