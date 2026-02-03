package com.ultraview;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner SC = new Scanner(System.in);

    public static String getNonEmpty(String msg) {
        while (true) {
            System.out.print(msg);
            String s = SC.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Input must not be empty.");
        }
    }

    public static int getInt(String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                int n = Integer.parseInt(SC.nextLine().trim());
                if (n < min || n > max) {
                    System.out.println("Please enter number in range " + min + " to " + max);
                } else {
                    return n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    public static boolean getYesNo(String msg) {
        while (true) {
            System.out.print(msg);
            String s = SC.nextLine().trim().toUpperCase();
            if ("Y".equals(s)) return true;
            if ("N".equals(s)) return false;
            System.out.println("Please enter Y or N.");
        }
    }

    public static String getCourse(String msg) {
        while (true) {
            System.out.print(msg);
            String input = SC.nextLine().trim();
            String valid = validateCourse(input);
            if (valid != null) return valid;
            System.out.println("Course must be Java, .Net, or C/C++.");
        }
    }

    public static String validateCourse(String input) {
        String s = input.toLowerCase();
        if (s.equals("java")) return "Java";
        if (s.equals(".net") || s.equals("net")) return ".Net";
        if (s.equals("c/c++") || s.equals("c++") || s.equals("c")) return "C/C++";
        return null;
    }
}
