/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestMethods;

import com.mycompany.textapp3.TextApp3;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author tumim
 */
public class TestText {

    //USERNAME TESTS
    @Test
    public void testValidUsername() {
        assertTrue(TextApp3.checkUserName("ab_1"));
    }

    @Test
    public void testInvalidUsername_NoUnderscore() {
        assertFalse(TextApp3.checkUserName("abcd1"));
    }

    @Test
    public void testInvalidUsername_TooLong() {
        assertFalse(TextApp3.checkUserName("abcde_1"));
    }

    //PASSWORD TESTS
    @Test
    public void testValidPassword() {
        assertTrue(TextApp3.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testInvalidPassword_NoUppercase() {
        assertFalse(TextApp3.checkPasswordComplexity("password1!"));
    }

    @Test
    public void testInvalidPassword_NoNumber() {
        assertFalse(TextApp3.checkPasswordComplexity("Password!"));
    }

    @Test
    public void testInvalidPassword_NoSpecialChar() {
        assertFalse(TextApp3.checkPasswordComplexity("Password1"));
    }

    //PHONE NUMBER TESTS
    @Test
    public void testValidPhoneNumber() {
        assertTrue(TextApp3.checkCellPhoneNumber("27838968976"));
    }

    @Test
    public void testInvalidPhoneNumber_WrongCode() {
        assertFalse(TextApp3.checkCellPhoneNumber("0838968976"));
    }

    @Test
    public void testInvalidPhoneNumber_Length() {
        assertFalse(TextApp3.checkCellPhoneNumber("27838968"));
    }

    //REGISTER USER TESTS
    @Test
    public void testRegisterSuccess() {
        String result = TextApp3.registerUser("ab_1", "Password1!", "27838968976");
        assertEquals("You have successfully registered", result);
    }

    @Test
    public void testRegisterInvalidUsername() {
        String result = TextApp3.registerUser("abcd1", "Password1!", "27838968976");
        assertTrue(result.contains("Username is invalid"));
    }

    @Test
    public void testRegisterInvalidPassword() {
        String result = TextApp3.registerUser("ab_1", "pass", "27838968976");
        assertTrue(result.contains("Password is invalid"));
    }

    @Test
    public void testRegisterInvalidPhone() {
        String result = TextApp3.registerUser("ab_1", "Password1!", "0838968976");
        assertTrue(result.contains("Cell phone number is invalid"));
    }

    //LOGIN TESTS
    @Test
    public void testLoginSuccess() {
        assertTrue(TextApp3.loginUser("ab_1", "Password1!", "ab_1", "Password1!"));
    }

    @Test
    public void testLoginFail() {
        assertFalse(TextApp3.loginUser("ab_1", "wrong", "ab_1", "Password1!"));
    }

    //LOGIN MESSAGE TESTS
    @Test
    public void testLoginMessageSuccess() {
        String result = TextApp3.returnLoginStatus(true, "ab_1");
        assertTrue(result.contains("You have successfully logged in"));
    }

    @Test
    public void testLoginMessageFail() {
        String result = TextApp3.returnLoginStatus(false, "ab_1");
        assertEquals("Username or password incorrect, please try again.", result);
    }
}
            

