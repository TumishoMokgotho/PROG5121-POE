/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.textapp3part2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tumim
 */
public class TextApp3Part2Test {
    
    public TextApp3Part2Test() {
    }

    /**
     * Test of checkMessageID method, of class TextApp3Part2.
     */

    // TEST MESSAGE ID

    @Test
    public void testCheckMessageID_Success() {

        // ID is 10 characters
        String messageID = "1234567890";

        boolean result =
                TextApp3Part2.checkMessageID(messageID);

        assertTrue(result);
    }

    @Test
    public void testCheckMessageID_Failure() {

        // ID is more than 10 characters
        String messageID = "123456789012";

        boolean result =
                TextApp3Part2.checkMessageID(messageID);

        assertFalse(result);
    }

    // TEST RECIPIENT NUMBER
    @Test
    public void testCheckRecipientCell_Success() {

        String recipient = "+27732419175";

        String expected =
                "Cell phone number successfully captured";

        String actual =
                TextApp3Part2.checkRecipientCell(recipient);

        assertEquals(expected, actual);
    }

    @Test
    public void testCheckRecipientCell_Failure() {

        String recipient = "0732419175";

        String expected =
                "Cell phone number entered is invalid";

        String actual =
                TextApp3Part2.checkRecipientCell(recipient);

        assertEquals(expected, actual);
    }

    // TEST MESSAGE HASH

    @Test
    public void testCreateMessageHash() {

        long messageID = 1234567890L;
        int messageNumber = 0;
        String message = "Hi tonight";

        String expected = "12:0:HITONIGHT";

        String actual =
                TextApp3Part2.createMessageHash(
                        messageID,
                        messageNumber,
                        message);

        assertEquals(expected, actual);
    }

    // TEST SENT MESSAGE OPTIONS
    
    @Test
    public void testSentMessage_Send() {

        String expected =
                "Message successfully sent";

        String actual =
                TextApp3Part2.SentMessage(1);

        assertEquals(expected, actual);
    }

    @Test
    public void testSentMessage_Delete() {

        String expected =
                "Press 0 to delete the message";

        String actual =
                TextApp3Part2.SentMessage(2);

        assertEquals(expected, actual);
    }

    @Test
    public void testSentMessage_Store() {

        String expected =
                "Message successfully stored";

        String actual =
                TextApp3Part2.SentMessage(3);

        assertEquals(expected, actual);
    }

    @Test
    public void testSentMessage_InvalidOption() {

        String expected =
                "Invalid option";

        String actual =
                TextApp3Part2.SentMessage(5);

        assertEquals(expected, actual);
    }

    // TEST MESSAGE LENGTH

    @Test
    public void testMessageLength_Success() {

        String message =
                "Hello this is a short message";

        boolean result =
                message.length() <= 250;

        assertTrue(result);
    }

    @Test
    public void testMessageLength_Failure() {

        String message =
                "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
              + "aaaa";

        boolean result =
                message.length() <= 250;

        assertFalse(result);
    }

    // TEST STORED MESSAGE ARRAY

    @Test
    public void testStoreMessageInArray() {

        String testMessage =
                "Test message stored";

        TextApp3Part2.messagesStored[0] =
                testMessage;

        assertEquals(
                testMessage,
                TextApp3Part2.messagesStored[0]);
    }
}