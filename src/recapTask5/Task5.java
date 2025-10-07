package recapTask5;

//5 zadacha

import java.util.Random;
import java.util.Scanner;

public class PasswordHealthChecker {

    String password;

    public PasswordHealthChecker(String password){
        this.password = password;
    }

    public boolean hasUpper() {
        for (int i = 0; i < this.password.length(); i++) {
            String singleLetter = String.valueOf(this.password.charAt(i));
            if (isNumber(singleLetter) || isSpecialSymbol(singleLetter)) continue;
            if (singleLetter.equals(singleLetter.toUpperCase())) return true;
        }
        return false;
    }

    public boolean hasLower() {
        for (int i = 0; i < this.password.length(); i++) {
            String singleLetter = String.valueOf(this.password.charAt(i));
            if (isNumber(singleLetter) || isSpecialSymbol(singleLetter)) continue;
            if (singleLetter.equals(singleLetter.toLowerCase())) return true;
        }
        return false;
    }

    public boolean hasDigit() {
        for (int i = 0; i < this.password.length(); i++) {
            if (isNumber(String.valueOf(this.password.charAt(i)))) return true;
        }
        return false;
    }

    public boolean hasSpecial() {
        for (int i = 0; i < this.password.length(); i++) {
            if (isSpecialSymbol(String.valueOf(this.password.charAt(i)))) return true;
        }
        return false;
    }

    public boolean isBiggerThan8(){
        return this.password.length() >= 8;
    }

    public boolean isNumber(String singleLetter){
        return switch (singleLetter) {
            case "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" -> true;
            default -> false;
        };
    }

    public boolean isSpecialSymbol(String singleLetter){
        return switch (singleLetter) {
            case "!", "@", "#", "$", "%", "^", "&", "*", "(", ")", "_", "-", "=", "+",
                 ".", "?", "/", ">", "<", ",", "[", "]", "{", "}", "|" -> true;
            default -> false;
        };
    }

    // NEW FEATURE 1: Compare password with another one
    public boolean comparePassword(String otherPassword) {
        return this.password.equals(otherPassword);
    }

    // NEW FEATURE 2: Check if pasword is strong
    public boolean isStrongPassword() {
        return hasUpper() && hasLower() && hasDigit() && hasSpecial() && isBiggerThan8();
    }

    // NEW FEATURE 3: Determin better password
    public String suggestBetterPassword() {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{}|<>,.?/";

        Random rand = new Random();
        StringBuilder suggestion = new StringBuilder();

        // Ensure at least one of each
        suggestion.append(upper.charAt(rand.nextInt(upper.length())));
        suggestion.append(lower.charAt(rand.nextInt(lower.length())));
        suggestion.append(digits.charAt(rand.nextInt(digits.length())));
        suggestion.append(special.charAt(rand.nextInt(special.length())));

        // Fill the rest randomly to reach at least 10 characters
        String all = upper + lower + digits + special;
        while (suggestion.length() < 10) {
            suggestion.append(all.charAt(rand.nextInt(all.length())));
        }

        return suggestion.toString();
    }


    public static void passwordInputCheck(String correctPassword) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String userInput = scanner.nextLine();

        PasswordHealthChecker checker = new PasswordHealthChecker(userInput);
        if (checker.comparePassword(correctPassword)) {
            System.out.println("Password match!");
        } else {
            System.out.println("Password does not match.");
        }

        // Check strength
        if (checker.isStrongPassword()) {
            System.out.println("Your password is strong.");
        } else {
            System.out.println("Your password is weak.");
            System.out.println("Suggested strong password: " + checker.suggestBetterPassword());

        }

        // MAIN method for testing
        public static void main(String[] args) {
            // Example correct password (could be loaded from a DB or file in real applications)
            String correctPassword = "MyStrong@123";
            passwordInputCheck(correctPassword);
        }

