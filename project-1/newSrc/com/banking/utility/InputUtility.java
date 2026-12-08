package com.banking.utility;
import java.util.*;

public class InputUtility {

    private static Scanner scanner = new Scanner(System.in);

    public static int getMenuOption(int maxOption) {
        int selection = -1;

        while (selection > maxOption || selection < 1) {
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine();

            try {
                selection = Integer.parseInt(input);
            } catch(Exception e) {
                System.out.println("Invalid selection.");
                continue;
            }

            if (selection > maxOption || selection < 1) {
                System.out.println("Invalid selection.");
            }
        }

        return selection;
    }


    public static double getFundAmt() {
        double amt = -1.0D;
        boolean isValid = false;

        while (!isValid) {
            String input = scanner.nextLine();
            
            try {
                amt = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount.");
                continue;
            }

            //Enforce only two decimal places
            if (amt != Math.round(amt * 100) / 100.0) {
                System.out.println("Invalid amount.");
                continue;
            }

            if (amt > 0.0) {
                isValid = true;
                continue;
            }
        }

        return amt;
    }


    public static int getInt() {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }

    public static double getDouble() {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }

    public static String getEmail() {
        while (true) {
            String input = scanner.nextLine();
            if (isValidEmail(input)) {
                return input;
            } else {
                System.out.println("Invalid input.");
            }
        }
    }

    private static boolean isValidEmail(String email) {
        if (
            email == null || //checked first to short-circuit the check and avoid null dereference
            email.equals("") ||
            email.length() < 6 || //shortest possible valid email format: a@b.co
            email.charAt(0) == '@' || //email can not end with an @ sign
            email.charAt(email.length() - 1) == '.' //email can not end in a dot
        )
        {
            return false;
        }
        
        boolean foundAtSign = false;
        boolean hasDot = false;
        int charsAfterDot = 0;

        for (int i = 0; i < email.length(); i++) {
            char letter = email.charAt(i);
            
            if (letter == '@') {
                if (foundAtSign) {
                    return false; //only one @ sign allowed
                } else {
                    foundAtSign = true;
                    continue;
                }
            }

            if (foundAtSign && letter == '.') {
                hasDot = true;
                continue;
            }

            if (hasDot) {
                charsAfterDot++;
            }

            if (charsAfterDot >= 2) {
                return true;
            }
        }

        return false;
    }

    
    public static String getPhone() {
        while (true) {
            String phone = scanner.nextLine();

            if (phone.length() != 10) {
                System.out.println("Invalid phone number.");
                continue;
            }

            //Make sure every character is a digit
            boolean isValid = true;
            for (int i = 0; i < phone.length(); i++) {
                char letter = phone.charAt(i);
                if (!Character.isDigit(letter)) {
                    System.out.println("Invalid phone number.");
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                return phone;
            }

        }
    }

    public static String strInput() {
        return scanner.nextLine();
    }
}
