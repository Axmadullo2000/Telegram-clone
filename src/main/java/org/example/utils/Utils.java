package org.example.utils;

import java.util.Scanner;

public class Utils {
    private static final Scanner textScanner = new Scanner(System.in);
    private static final Scanner intScanner = new Scanner(System.in);

    public static String currentUserId = "";

    public static Integer getNumeric(String text) {
        System.out.print(text + ": ");

        return intScanner.nextInt();
    }

    public static String getText(String text) {
        System.out.print(text + ": ");

        return textScanner.nextLine();
    }

}
