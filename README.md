# 🚗 Car Parking Management System - Login Page

This Java Swing application provides a simple login interface for the Car Parking Management System. It serves as the entry point for users to authenticate before accessing the dashboard.

## 📋 Features

- GUI-based login form using Java Swing
- Username and password input fields
- Login and Reset buttons with color-coded styling
- Dummy login validation (username: `admin`, password: `1234`)
- Success and error messages displayed dynamically
- Responsive layout with custom background color

## 🛠️ Technologies Used

- Java SE
- Swing (JFrame, JLabel, JTextField, JPasswordField, JButton)
- AWT (Font, Color, Container, Event Handling)

## 🚀 How to Run

1. Ensure you have Java installed (JDK 8 or higher).
2. Compile the program:

   ```bash
   javac com/parking/ui/LoginPage.java
   ```

3. Run the application:

   ```bash
   java com.parking.ui.LoginPage
   ```

## 🔐 Login Credentials

This version uses hardcoded credentials for demonstration:

- **Username:** `admin`
- **Password:** `1234`

> You can modify the validation logic in the `actionPerformed` method to connect with a database or authentication service.

## 📦 Folder Structure

```
src/
└── com/
    └── parking/
        └── ui/
            └── LoginPage.java
```

## 📌 Notes

- The dashboard window is referenced but not implemented. Uncomment `new Dashboard();` and create the corresponding class to extend functionality.
- The UI is styled to match a green-tinted dashboard theme.



# 💳 Payment Page – Car Parking Management System

A Java Swing-based Payment Interface designed as part of the Car Parking Management System project.
This GUI simulates a credit/debit card payment screen for users to securely pay their parking charges.

#🧩 Overview

The PaymentPage class provides a clean and interactive window for processing payments.
It collects essential card details, performs input validation, and simulates a successful or failed payment scenario.

This module is independent and can be linked to your LoginPage or Dashboard components.

#💻 Features

✅ Intuitive, user-friendly layout
✅ Field validation (Card No, Expiry, CVV)
✅ Real-time error feedback
✅ Payment simulation for testing
✅ Integration-ready for backend payment APIs
✅ Matches design theme (light green background for visual consistency)

#🧠 How It Works

Launch the program.

Enter your card details:

Name on Card

16-digit Card Number

Expiry Date (MM/YY)

3-digit CVV

Click Pay to simulate a payment.

✅ Displays “Payment Successful!” for valid entries.

❌ Displays error messages for invalid or incomplete inputs.

Click Cancel to close the payment window.

#🛠️ Technologies Used

Java 8+

Swing (javax.swing)

AWT (java.awt) for layout & event handling

📁 Project Structure
com/
└── parking/
    └── ui/
        └── PaymentPage.java


Each component (like LoginPage, PaymentPage, etc.) can have its own README.md file if stored in separate folders.

#🚀 How to Run

Compile the file:

javac com/parking/ui/PaymentPage.java


Run the program:

java com.parking.ui.PaymentPage


The Payment GUI window will appear with test user and amount pre-filled.

⚙️ Example Usage
// Example: Create a payment page after login
new PaymentPage("Admin", 250.00);

#🧩 Integration Notes

You can connect this payment page to:

Dashboard module (for parking fee calculation)

ReceiptPage (for payment confirmation)

Database or API layer (for real payment gateway integration)

Sample integration line:

// new ReceiptPage(userName, amountDue, transactionID);

#🧑‍💻 Author

Devalakshmi Mohandas
Student Project — Car Parking Management System (Java Swing)

#📜 License

This project is open for educational and learning purposes.
You are free to modify, extend, and integrate it with your full system.
