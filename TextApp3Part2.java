/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.textapp3part2;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author tumim
 */
public class TextApp3Part2 {

    // arrays for stored messages
    static String[] messagesStored = new String[100];
    static int storedCount = 0;

    // check if message ID is valid
    public static boolean checkMessageID(String messageID) {

        if (messageID.length() <= 10) {

            return true;

        } else {

            return false;
        }
    }

    // check recipient cell number
    public static String checkRecipientCell(String recipient) {

        if (recipient.startsWith("+27") && recipient.length() <= 12) {

            return "Cell phone number successfully captured";

        } else {

            return "Cell phone number entered is invalid";
        }
    }

    // create message hash
    public static String createMessageHash(long messageID,
                                           int messageNumber,
                                           String message) {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String firstTwoNumbers =
                String.valueOf(messageID).substring(0, 2);

        String hash =
                firstTwoNumbers + ":" +
                messageNumber + ":" +
                firstWord + lastWord;

        return hash.toUpperCase();
    }

    // send message method
    public static String SentMessage
        (int choice1) {

        if (choice1 == 1) {

            return "Message successfully sent";

        } else if (choice1 == 2) {

            return "Press 0 to delete the message";

        } else if (choice1 == 3) {

            return "Message successfully stored";

        } else {

            return "Invalid option";
        }
    }

    // store message in JSON file
    public static void storeMessage(String messageID,
                                    String messageHash,
                                    String recipient,
                                    String message) {

        try {

            FileWriter file =
                    new FileWriter("storedMessages.json", true);

            file.write("{\n");
            file.write("\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"MessageHash\":\"" + messageHash + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\"\n");
            file.write("}\n");

            file.close();

        } catch (IOException e) {

            System.out.println("Error saving message");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int messagesSent = 0;
        String message;

        System.out.println("Login successful");
        System.out.println("Welcome to QuickChat");

        System.out.print("How many messages do you want to send: ");
        int totalMessages = input.nextInt();
        input.nextLine();

        int choice2 = 0;

        while (choice2 != 3) {

            System.out.println("\n1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Exit");

            System.out.print("Pick an option: ");
            choice2 = input.nextInt();
            input.nextLine();

            if (choice2 == 1) {

                if (messagesSent < totalMessages) {

                    // recipient number
                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    System.out.println(
                            checkRecipientCell(recipient));

                    if (recipient.startsWith("+27")
                            && recipient.length() <= 12) {

                        // enter message
                        System.out.print("Enter your message: ");
                        message = input.nextLine();

                        if (message.length() > 250) {

                            System.out.println(
                                    "Message must be less than 250 characters");

                        } else {

                            // generate message ID
                            long messageID =
                                    1000000000L +
                                    (long)(random.nextDouble()
                                    * 9000000000L);

                            // check message ID
                            boolean validID =
                                    checkMessageID(
                                    String.valueOf(messageID));

                            if (validID == true) {

                                System.out.println(
                                        "Message ID successfully created");

                            } else {

                                System.out.println(
                                        "Message ID invalid");
                            }

                            // create hash
                            String messageHash =
                                    createMessageHash(
                                    messageID,
                                    messagesSent,
                                    message);

                            // options
                            System.out.println("\nChoose option");
                            System.out.println("1. Send Message");
                            System.out.println("2. Delete Message");
                            System.out.println(
                                    "3. Store Message to send later");

                            int sendOption = input.nextInt();
                            input.nextLine();

                            System.out.println(
                                    SentMessage(sendOption));

                            // send message
                            if (sendOption == 1) {

                                System.out.println(
                                        "\nMessage Details");

                                System.out.println(
                                        "Message ID: "
                                        + messageID);

                                System.out.println(
                                        "Message Hash: "
                                        + messageHash);

                                System.out.println(
                                        "Recipient: "
                                        + recipient);

                                System.out.println(
                                        "Message: "
                                        + message);

                                messagesSent++;

                            }

                            // delete message
                            else if (sendOption == 2) {

                                System.out.println(
                                        "Message deleted");

                            }

                            // store message
                            else if (sendOption == 3) {

                                messagesStored[storedCount]
                                        = message;

                                storeMessage(
                                        String.valueOf(messageID),
                                        messageHash,
                                        recipient,
                                        message);

                                storedCount++;

                                System.out.println(
                                        "Message stored in JSON file");
                            }
                        }

                    } else {

                        System.out.println(
                                "Cell phone number entered is invalid");
                    }

                } else {

                    System.out.println(
                            "You have reached your message limit");
                }
            }

            switch (choice2) {

                case 2:

                    System.out.println("Coming Soon");
                    break;

                case 3:

                    System.out.println("Goodbye");
                    break;

                default:

                    if (choice2 != 1) {

                        System.out.println("Invalid option");
                    }

                    break;
            }
        }
    }
}