
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.textapp3;

/**
 *
 * @author tumim
 */
import java.util.Scanner;

public class TextApp3 {

    //Check username
    public static boolean checkUserName(String userName) {
        return userName.contains("_") && userName.length() <= 5;
    }

    //Check password
    public static boolean checkPasswordComplexity(String userPassword) {
        
    //Declarations
        boolean passLength = userPassword.length() >= 8;
        boolean uppercase = false;
        boolean hasDigit = false;
        boolean specialChar = false;

        for (int i = 0; i < userPassword.length(); i++) {
            char pass = userPassword.charAt(i);

            if (Character.isUpperCase(pass)) {
                uppercase = true;
            } else if (Character.isDigit(pass)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(pass)) {
                specialChar = true;
            }
        }
        return passLength && uppercase && hasDigit && specialChar;
    }

    // Check phone number
    public static boolean checkCellPhoneNumber(String phoneNum) {

        boolean phoneValid = true;

        if (!phoneNum.startsWith("27")) {
            phoneValid = false;
        }
        if (phoneNum.length() != 11) {
            phoneValid = false;
        }

        for (int i = 0; i < phoneNum.length(); i++) {
            char passNum = phoneNum.charAt(i);

            if (!Character.isDigit(passNum)) {
                phoneValid = false;
            }
        }
        return phoneValid;
    }

    // Register user
    public static String registerUser(String userName, String userPassword, String phoneNum) {

        if (!checkUserName(userName)) {
            return "Username is invalid\nplease ensure that your username contains an underscore and is no more than five characters in length";
        }
        if (!checkPasswordComplexity(userPassword)) {
            return "Password is invalid\nplease ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }
        if (!checkCellPhoneNumber(phoneNum)) {
            return "Cell phone number is invalid or does not contain international code";
        }
        return "You have successfully registered";
    }

    // Login check
    public static boolean loginUser(String userName, String userPassword, String correctUserName, String correctUserPassword) {
        return userName.equals(correctUserName) && userPassword.equals(correctUserPassword);
    }

    // Return login message
    public static String returnLoginStatus(boolean isLoggedIn, String userName) {

        if (isLoggedIn) {
            return "You have successfully logged in";  
        }
        return "Username or password incorrect, please try again.";
    }

    // MAIN
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // User input
        
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();
        
        System.out.print("\nEnter your last name: ");
         String lastName = input.nextLine();
        
        System.out.print("Enter a username: ");
        String userName = input.nextLine();

        System.out.print("Enter a password: ");
        String userPassword = input.nextLine();

        System.out.print("Enter phone number: +");
        String phoneNum = input.nextLine();

        // Register
        String message = registerUser(userName, userPassword, phoneNum);
        System.out.println(message);

        // Store correct details
        String correctUserName = userName;
        String correctUserPassword = userPassword;

        // Login
        System.out.print("Enter username: ");
        userName = input.nextLine();

        System.out.print("Enter password: ");
        userPassword = input.nextLine();

        boolean isLoggedIn = loginUser(userName, userPassword, correctUserName, correctUserPassword);

                System.out.println(returnLoginStatus(isLoggedIn, userName));
    }
}
