package com.atm;

import java.util.Scanner;

public class ATM {

    private ATMService service = new ATMService();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n===== ATM SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Set PIN: ");
                    int pin = sc.nextInt();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    service.createAccount(accNo, name, pin, bal);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int loginAcc = sc.nextInt();
                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    Account user = service.login(loginAcc, loginPin);

                    if (user != null) {
                        userMenu(user);
                    }
                    break;

                case 3:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }

    private void userMenu(Account user) {

        int choice;

        do {
            System.out.println("\nWelcome " + user.getName());
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Logout");
            System.out.print("Choose Option: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.checkBalance(user);
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    service.deposit(user, sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter Amount: ");
                    service.withdraw(user, sc.nextDouble());
                    break;

                case 4:
                    System.out.println("Logged Out Successfully!");
                    break;
            }

        } while (choice != 4);
    }
}