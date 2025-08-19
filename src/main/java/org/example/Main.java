package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skipping number 3");
                continue;
            }
            if (i == 5) {
                System.out.println("Breaking at number 5");
                break;
            }
            System.out.println("i = " + i);
        }
    }
}