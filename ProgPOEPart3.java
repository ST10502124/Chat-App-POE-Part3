import java.util.*;

public class ProgPOEPart3 {

    static ArrayList<String> sentMessages = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> storedMessages = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();
    static ArrayList<String> recipients = new ArrayList<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Preload test data (IMPORTANT for marks)
        loadTestData();

        boolean running = true;

        while (running) {

            System.out.println("\n1) Show Sent Messages");
            System.out.println("2) Show Stored Messages");
            System.out.println("3) Longest Message");
            System.out.println("4) Search by Message ID");
            System.out.println("5) Search by Recipient");
            System.out.println("6) Delete by Hash");
            System.out.println("7) Display Report");
            System.out.println("8) Exit");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1:
                    showSentMessages();
                    break;

                case 2:
                    showStoredMessages();
                    break;

                case 3:
                    displayLongestMessage();
                    break;

                case 4:
                    searchByMessageID(input);
                    break;

                case 5:
                    searchByRecipient(input);
                    break;

                case 6:
                    deleteByHash(input);
                    break;

                case 7:
                    displayReport();
                    break;

                case 8:
                    running = false;
                    break;
            }
        }
    }

    // =========================
    // LOAD TEST DATA
    // =========================
    public static void loadTestData() {

        // Message 1 (Sent)
        sentMessages.add("Did you get the cake?");
        recipients.add("+27834557896");
        messageIDs.add("001");
        messageHashes.add("00:0:DIDCAKE");

        // Message 2 (Stored)
        storedMessages.add("Where are you? You are late! I have asked you to be on time.");
        recipients.add("+27838884567");
        messageIDs.add("002");
        messageHashes.add("00:1:WHERE TIME");

        // Message 3 (Disregarded)
        disregardedMessages.add("Yohoooo, I am at your gate.");
        recipients.add("+27834484567");
        messageIDs.add("003");
        messageHashes.add("00:2:YOHOGATE");

        // Message 4 (Sent)
        sentMessages.add("It is dinner time!");
        recipients.add("0838884567");
        messageIDs.add("004");
        messageHashes.add("00:3:DINNER TIME");

        // Message 5 (Stored)
        storedMessages.add("Ok, I am leaving without you.");
        recipients.add("+27838884567");
        messageIDs.add("005");
        messageHashes.add("00:4:OK YOU");
    }

    // =========================
    // FEATURES
    // =========================

    public static void showSentMessages() {
        System.out.println("\nSent Messages:");
        for (String msg : sentMessages) {
            System.out.println(msg);
        }
    }

    public static void showStoredMessages() {
        System.out.println("\nStored Messages:");
        for (String msg : storedMessages) {
            System.out.println(msg);
        }
    }

    public static void displayLongestMessage() {

        String longest = "";

        for (String msg : storedMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }

        System.out.println("Longest Message:");
        System.out.println(longest);
    }

    public static void searchByMessageID(Scanner input) {

        System.out.print("Enter Message ID: ");
        String id = input.nextLine();

        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id)) {
                System.out.println("Recipient: " + recipients.get(i));
                System.out.println("Message Found");
                return;
            }
        }

        System.out.println("Message not found.");
    }

    public static void searchByRecipient(Scanner input) {

        System.out.print("Enter recipient: ");
        String rec = input.nextLine();

        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equals(rec)) {
                if (i < storedMessages.size()) {
                    System.out.println(storedMessages.get(i));
                }
            }
        }
    }

    public static void deleteByHash(Scanner input) {

        System.out.print("Enter hash: ");
        String hash = input.nextLine();

        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {

                if (i < storedMessages.size()) {
                    System.out.println("Message deleted: " + storedMessages.get(i));
                    storedMessages.remove(i);
                }

                return;
            }
        }

        System.out.println("Hash not found.");
    }

    public static void displayReport() {

        System.out.println("\n--- REPORT ---");

        for (int i = 0; i < sentMessages.size(); i++) {

            System.out.println("Hash: " + messageHashes.get(i));
            System.out.println("Recipient: " + recipients.get(i));
            System.out.println("Message: " + sentMessages.get(i));
            System.out.println("----------------------");
        }
    }
}
