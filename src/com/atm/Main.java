package com.atm;

public class Main {

    public static void main(String[] args) {

        DatabaseSetup.createTable();

        ATM atm = new ATM();
        atm.start();
    }
}