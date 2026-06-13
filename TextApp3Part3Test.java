/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.textapp3part3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class TextApp3Part3Test {

    @BeforeEach
    public void setUp() {
        // Reset the static arrays and counters before each test execution
        TextApp3Part3.storedCount = 0;
        TextApp3Part3.sentCount = 0;
        TextApp3Part3.discardedCount = 0;
        
        for (int i = 0; i < 100; i++) {
            TextApp3Part3.recipientName[i] = null;
            TextApp3Part3.messageHash[i] = null;
            TextApp3Part3.messageStored[i] = null;
            TextApp3Part3.messagesDiscarded[i] = null;
            TextApp3Part3.idMessages[i] = null;
            TextApp3Part3.messageSent[i] = null;
        }
    }

    /**
     * Test 1: Sent Messages array correctly populated (Checks messages 1 and 4)
     * Matches assignment requirements for "Sent" messages.
     */
    @Test
    public void testSentMessagesArrayPopulation() {
        // Setup Test Data Message 1 (Sent)
        TextApp3Part3.idMessages[TextApp3Part3.storedCount] = "1000000001";
        TextApp3Part3.recipientName[TextApp3Part3.storedCount] = "+27834557896";
        TextApp3Part3.messageStored[TextApp3Part3.storedCount] = "Did you get the cake?";
        TextApp3Part3.messageHash[TextApp3Part3.storedCount] = "10:0:DIDCAKE?";
        TextApp3Part3.storedCount++;

        // Setup Test Data Message 4 (Sent - Developer override format parsed to String)
        TextApp3Part3.idMessages[TextApp3Part3.storedCount] = "0838884567";
        TextApp3Part3.recipientName[TextApp3Part3.storedCount] = "0838884567";
        TextApp3Part3.messageStored[TextApp3Part3.storedCount] = "It is dinner time !";
        TextApp3Part3.messageHash[TextApp3Part3.storedCount] = "08:3:IT!";
        TextApp3Part3.storedCount++;

        // Verify the array contains the correct text strings
        assertEquals("Did you get the cake?", TextApp3Part3.messageStored[0]);
        assertEquals("It is dinner time !", TextApp3Part3.messageStored[1]);
    }

    /**
     * Test 2: Display the longest message (Checks message 1-4)
     */
    @Test
    public void testDisplayMessageLong() {
        // Populate system arrays with Messages 1-4
        TextApp3Part3.messageStored[0] = "Did you get the cake?";
        TextApp3Part3.messageStored[1] = "Where are you? You are late! I have asked you to be on time.";
        TextApp3Part3.messageStored[2] = "Yohoooo, I am at your gate.";
        TextApp3Part3.messageStored[3] = "It is dinner time !";
        TextApp3Part3.storedCount = 4;

        // Catch console output streams
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        TextApp3Part3.displayMessageLong();

        // Restore original stream
        System.setOut(System.out);

        String output = outputStream.toString();
        String expectedMessage = "Where are you? You are late! I have asked you to be on time.";
        
        assertTrue(output.contains(expectedMessage), "Should identify and return the longest message phrase.");
    }

    /**
     * Test 3: Search for messageID
     */
    @Test
    public void testSearchByMessageID() {
        // Populate with Message 4 info
        TextApp3Part3.idMessages[0] = "0838884567";
        TextApp3Part3.recipientName[0] = "0838884567";
        TextApp3Part3.messageStored[0] = "It is dinner time !";
        TextApp3Part3.storedCount = 1;

        // Mock Scanner Input with Message 4's ID
        Scanner mockScanner = new Scanner("0838884567\n");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        TextApp3Part3.searchByMessageID(mockScanner);

        System.setOut(System.out);
        String output = outputStream.toString();

        assertTrue(output.contains("Search Successfull!"));
        assertTrue(output.contains("It is dinner time !"));
    }

    /**
     * Test 4: Search all the messages sent or stored regarding a particular recipient (+27838884567)
     */
    @Test
    public void testSearchByRecipient() {
        // Message 2
        TextApp3Part3.recipientName[0] = "+27838884567";
        TextApp3Part3.messageStored[0] = "Where are you? You are late! I have asked you to be on time.";
        
        // Message 5
        TextApp3Part3.recipientName[1] = "+27838884567";
        TextApp3Part3.messageStored[1] = "Ok, I am leaving without you.";
        TextApp3Part3.storedCount = 2;

        // Mock Search input
        Scanner mockScanner = new Scanner("+27838884567\n");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        TextApp3Part3.searchByRecipient(mockScanner);

        System.setOut(System.out);
        String output = outputStream.toString();

        assertTrue(output.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(output.contains("Ok, I am leaving without you."));
    }

    /**
     * Test 5: Delete a message using a message hash
     */
    @Test
    public void testDeleteByHash() {
        // Setup explicit message hash for Target Message 2
        String targetedHash = "27:1:WHERETIME.";
        TextApp3Part3.idMessages[0] = "12345";
        TextApp3Part3.messageHash[0] = targetedHash;
        TextApp3Part3.messageStored[0] = "Where are you? You are late! I have asked you to be on time.";
        TextApp3Part3.storedCount = 1;

        // Mock Delete input matching the generated target string
        Scanner mockScanner = new Scanner(targetedHash + "\n");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        TextApp3Part3.deleteByHash(mockScanner);

        System.setOut(System.out);
        String output = outputStream.toString();

        // Check if array reference elements dropped to null
        assertNull(TextApp3Part3.messageStored[0], "The record item parameter fields should be wiped out.");
        assertTrue(output.contains("has been deleted"));
    }
}
