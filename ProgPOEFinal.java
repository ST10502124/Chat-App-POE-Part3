import java.util.*;

public class ProgPOEFinal {

    static Scanner input = new Scanner(System.in);

    // Arrays (Part 3 requirement)
    static ArrayList<String> sentMessages = new ArrayList<>();
    static ArrayList<String> storedMessages = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> recipients = new ArrayList<>();

    static int messageCount = 0;

    public static void main(String[] args) {

        // ===== PART 1: LOGIN =====
        if (!login()) {
            return;
        }

        System.out.println("Welcome to QuickChat");

        boolean running = true;

        while (running) {

            System.out.println("\n1) Send Messages");
            System.out.println("2) Show Sent Messages");
            System.out.println("3) Show Stored Messages");
            System.out.println("4) Longest Message");
            System.out.println("5) Search by Message ID");
            System.out.println("6) Search by Recipient");
            System.out.println("7) Delete by Hash");
            System.out.println("8) Display Report");
            System.out.println("9) Quit");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1:
                    sendMessages();
                    break;

                case 2:
                    showSentMessages();
                    break;

                case 3:
                    showStoredMessages();
                    break;

                case 4:
                    longestMessage();
                    break;

                case 5:
                    searchByID();
                    break;

                case 6:
                    searchByRecipient();
                    break;

                case 7:
                    deleteByHash();
                    break;

                case 8:
                    displayReport();
                    break;

                case 9:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    // ===== LOGIN (PART 1) =====
    public static boolean login() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (username.equals("admin") && password.equals("1234")) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Login failed.");
            return false;
        }
    }

    // ===== SEND MESSAGES (PART 2) =====
    public static void sendMessages() {

        System.out.print("How many messages do you want to send: ");
        int num = input.nextInt();
        input.nextLine();

        for (int i = 0; i < num; i++) {

            System.out.println("\nMessage " + (i + 1));

            String messageID = generateID();
            System.out.println("Message ID: " + messageID);

            String recipient = getValidRecipient();

            System.out.print("Enter message: ");
            String message = input.nextLine();

            if (message.length() > 250) {
                System.out.println("Message too long.");
                i--;
                continue;
            }

            String hash = createHash(messageID, message, i);
            System.out.println("Hash: " + hash);

            System.out.println("1) Send");
            System.out.println("2) Store");
            System.out.println("3) Disregard");

            int choice = input.nextInt();
            input.nextLine();

            // store common data
            messageIDs.add(messageID);
            messageHashes.add(hash);
            recipients.add(recipient);

            switch (choice) {
                case 1:
                    sentMessages.add(message);
                    System.out.println("Message successfully sent.");
                    break;

                case 2:
                    storedMessages.add(message);
                    System.out.println("Message stored.");
                    break;

                case 3:
                    disregardedMessages.add(message);
                    System.out.println("Message disregarded.");
                    break;
            }

            messageCount++;
        }
    }

    // ===== VALIDATE RECIPIENT =====
    public static String getValidRecipient() {

        while (true) {
            System.out.print("Enter recipient number (+27...): ");
            String number = input.nextLine();

            if (number.startsWith("+27") && number.length() <= 13) {
                return number;
            } else {
                System.out.println("Invalid number.");
            }
        }
    }

    // ===== GENERATE ID =====
    public static String generateID() {
        return String.valueOf((int)(Math.random() * 1000000000));
    }

    // ===== CREATE HASH =====
    public static String createHash(String id, String message, int index) {

        String[] words = message.split(" ");
        String first = words[0];
        String last = words[words.length - 1];

        return id.substring(0, 2) + ":" + index + ":" + (first + last).toUpperCase();
    }

    // ===== SHOW SENT =====
    public static void showSentMessages() {
        for (String msg : sentMessages) {
            System.out.println(msg);
        }
    }

    // ===== SHOW STORED =====
    public static void showStoredMessages() {
        for (String msg : storedMessages) {
            System.out.println(msg);
        }
    }

    // ===== LONGEST MESSAGE =====
    public static void longestMessage() {

        String longest = "";

        for (String msg : storedMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }

        System.out.println("Longest message:");
        System.out.println(longest);
    }

    // ===== SEARCH BY ID =====
    public static void searchByID() {

        System.out.print("Enter ID: ");
        String id = input.nextLine();

        for (int i = 0; i < messageIDs.size(); i++) {
            if (messageIDs.get(i).equals(id)) {
                System.out.println("Recipient: " + recipients.get(i));
                return;
            }
        }

        System.out.println("Not found.");
    }

    // ===== SEARCH BY RECIPIENT =====
    public static void searchByRecipient() {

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

    // ===== DELETE BY HASH =====
    public static void deleteByHash() {

        System.out.print("Enter hash: ");
        String hash = input.nextLine();

        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(hash)) {

                if (i < storedMessages.size()) {
                    System.out.println("Deleted: " + storedMessages.get(i));
                    storedMessages.remove(i);
                }

                return;
            }
        }

        System.out.println("Hash not found.");
    }

    // ===== REPORT =====
    public static void displayReport() {

        System.out.println("\n--- REPORT ---");

        for (int i = 0; i < sentMessages.size(); i++) {

            System.out.println("Hash: " + messageHashes.get(i));
            System.out.println("Recipient: " + recipients.get(i));
            System.out.println("Message: " + sentMessages.get(i));
            System.out.println("--------------------");
        }
    }
}