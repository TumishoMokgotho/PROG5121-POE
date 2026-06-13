/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.textapp3part3;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author tumim
 */
public class TextApp3Part3 {
    
// arrays for stored messages
    static String[] recipientName = new String[100];
    
    static String[] messageHash = new String[100];
    
    static String[] messageStored = new String[100];
    
    static String[] messagesDiscarded = new String[100];
    
    static String[] idMessages = new String[100];
    
    static String[] messageSent = new String[100];
    
    static int sentCount = 0;
    static int discardedCount = 0;
    static int storedCount = 0;
    

    // Validate message ID (To check)
    public static boolean validMessageID(String messageId) {
       return messageId.length() <= 10;
    }

    // Validate recipient cell number
    public static String validRecipientCell(String recipient) {
        if (recipient.startsWith("+27") && recipient.length() <= 12) {
            return "Cell phone number successfully captured";
        } else {
            return "Cell phone number entered is invalid";
        }
    }

    // generate message hash
    public static String generateMessageHash(long messageID, int messageNumber, String message) {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String firstTwoNumbers = String.valueOf(messageID).substring(0, 2);

        String hash = firstTwoNumbers + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // send message method
    public static String SentMessage(int choice1) {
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
    public static void storeMessage(String messageID, String[] messageHashArray, String recipient, String message) {
        try {
            FileWriter file = new FileWriter("storedMessages.json", true);

            file.write("{\n");
            file.write("\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"MessageHash\":\"" + messageHashArray[storedCount] + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\"\n");
            file.write("}\n");

            file.close();
            
        } catch (IOException e) {
            
            System.out.println("Error saving message");
        }
    }
    
    // -----------------------PART 3-----------------------

    // Display the sender
    public static void displaySenderRecipient() {
        if (storedCount == 0) {
            
            System.out.println("No stored messages");
            return;
        }
        System.out.println("\nStored recipients and senders");
        for (int i = 0; i < storedCount; i++) {
            
            if (idMessages[i] != null) {
                System.out.println("Message [" + (i+1) + "] Recipient: " + recipientName[i]);
            }
        }
    }

    // Display the longest stored message
    public static void displayMessageLong() {
        if (storedCount == 0) {
            
            System.out.println("No messages stored.");
            return;
        }
        String longest = "";
        for (int i = 0; i < storedCount; i++) {
            
            if (messageStored[i] != null && messageStored[i].length() > longest.length()) {
                longest = messageStored[i];
            }
        }
        System.out.println("\nLongest message stored: \"" + longest + "\" (" + longest.length() + " characters)");
    }

    // Search for a message ID and display the same recipient and message
    public static void searchByMessageID(Scanner scanner) {
        
        System.out.print("Enter Message ID to search: ");
        String searchID = scanner.nextLine();
        boolean found = false;

        for (int i = 0; i < storedCount; i++) {
            if (idMessages[i] != null && idMessages[i].equals(searchID)) {
                System.out.println("\nSearch Successfull!");
                
                System.out.println("Recipient: " + recipientName[i]);
                
                System.out.println("Message: " + messageStored[i]);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("No stored message found with ID: " + searchID);
    }

    //Search for all the messages stored for a recipient
    public static void searchByRecipient(Scanner input) {
        
        
        System.out.print("Enter Recipient cell number: ");
        String searchRecipient = input.nextLine();
        boolean found = false;

        System.out.println("\nSearch Results for " + searchRecipient + ":");
        for (int i = 0; i < storedCount; i++) {
            
            if (recipientName[i] != null && recipientName[i].equals(searchRecipient)) {
                System.out.println("- " + messageStored[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No stored messages found for this recipient.");
    }

    //Deleting message using hash
    public static void deleteByHash(Scanner scanner) {
        
        System.out.print("Enter Message Hash to delete: ");
        String searchHash = scanner.nextLine().toUpperCase();
        
        boolean found = false;

        for (int i = 0; i < storedCount; i++) {
            if (messageHash[i] != null && messageHash[i].equals(searchHash)) {
                // Delete message from array
                idMessages[i] = null;
                messageHash[i] = null;
                recipientName[i] = null;
                messageStored[i] = null;
                System.out.println("Message with hash " + searchHash + " has been deleted");
                
                found = true;
               
                break;
            }
        }
        if (!found) System.out.println("Message Hash does not exist.");
    }

    //Display a report
    public static void displayReport() {
        
        if (storedCount == 0) {
            System.out.println("No data found to generate a report.");
            return;
        }
        System.out.println("\n---------------------------------------------------");
        System.out.println("      Messages Stored Report");
        System.out.println("-----------------------------------------------------");
        for (int i = 0; i < storedCount; i++) {
            if (idMessages[i] != null) {
                System.out.println("Record #" + (i + 1));
                System.out.println("ID: " + idMessages[i]);
                System.out.println("Hash: " + messageHash[i]);
                System.out.println("Recipient: " + recipientName[i]);
                System.out.println("Message: " + messageStored[i]);
                System.out.println("-----------------------------------------------------");
            }
        }
    }
    
    //SubMenu method
    public static void messageStoredMenu(Scanner input) {
        
        int option = 0;

        while (option != 6) {
            System.out.println("\nMessages Stored Menu");
            System.out.println("1.Display recipient and sender");
            
            System.out.println("2. Display longest message");
            System.out.println("3. Search using message ID");
            
            System.out.println("4.Search using recipient");
            System.out.println("5. Delete using hash");
            
            System.out.println("6.Full report and exit");

            System.out.print("Pick an option: ");
            option = input.nextInt();

            switch(option) {
                
                case 1 -> displaySenderRecipient();
                
                case 2 -> displayMessageLong();
                
                case 3 -> searchByMessageID(input);
                
                case 4 -> searchByRecipient(input);
                
                case 5 -> deleteByHash(input);
                
                case 6 -> {
                    
                    displayReport(); // Generates full report before leaving submenu
                    System.out.println("Exiting messages stored menu...");
                }
                default -> System.out.println("Invalid option");
            }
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
            System.out.println("4. Messages stored");

            System.out.print("Pick an option: ");
            choice2 = input.nextInt();
            input.nextLine();

            if (choice2 == 1) {
                if (messagesSent < totalMessages) {
                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    System.out.println(validRecipientCell(recipient));

                    if (recipient.startsWith("+27") && recipient.length() <= 12) {
                        System.out.print("Enter your message: ");
                        message = input.nextLine();

                        if (message.length() > 250) {
                            System.out.println("Message must be less than 250 characters");
                        } else {
                            // generate message ID
                            long messageID = 1000000000L + (long)(random.nextDouble() * 9000000000L);

                            // check message ID
                            boolean validID = validMessageID(String.valueOf(messageID));

                            if (validID == true) {
                                System.out.println("Message ID successfully created");
                            } else {
                                System.out.println("Message ID invalid");
                            }

                            // create hash
                            String generateHash = generateMessageHash(messageID, messagesSent, message);

                            // options
                            System.out.println("\nChoose option");
                            System.out.println("1. Send Message");
                            System.out.println("2. Delete Message");
                            System.out.println("3. Store Message to send later");

                            int sendOption = input.nextInt();
                            input.nextLine();

                            System.out.println(SentMessage(sendOption));

                            // option 1: Send message tracking
                            if (sendOption == 1) {
                                messageStored[storedCount] = message;
                                messageHash[storedCount] = generateHash;
                                idMessages[storedCount] = String.valueOf(messageID);
                                recipientName[storedCount] = recipient;
                                
                                System.out.println("\nMessage Details");
                                System.out.println("Message ID: " + messageID);
                                System.out.println("Message Hash: " + generateHash);
                                System.out.println("Recipient: " + recipient);
                                System.out.println("Message: " + message);

                                storedCount++;
                                messagesSent++;
                            }
                            // option 2: delete message tracking
                            else if (sendOption == 2) {
                                messagesDiscarded[discardedCount] = message;
                                discardedCount++;
                                System.out.println("Message deleted");
                            }
                            // option 3: store message tracking
                            else if (sendOption == 3) {
                                messageStored[storedCount] = message;
                                messageHash[storedCount] = generateHash;
                                idMessages[storedCount] = String.valueOf(messageID);
                                recipientName[storedCount] = recipient;

                                // Fixed syntax crash argument passing
                                storeMessage(String.valueOf(messageID), messageHash, recipient, message);

                                storedCount++; // Incremented exactly once here now
                                System.out.println("Message stored in JSON file");
                            }
                        }
                    } else {
                        System.out.println("Cell phone number entered is invalid");
                    }
                } else {
                    System.out.println("You have reached your message limit");
                }
            }

            switch (choice2) {
                case 2:
                    System.out.println("Coming Soon");
                    break;
                case 3:
                    System.out.println("Goodbye");
                    break;
                case 4:
                    messageStoredMenu(input);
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
