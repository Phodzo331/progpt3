package messagereport;

import javax.swing.*;
import java.util.ArrayList;

public class MessageReport {
    private final ArrayList<String> sentMessages = new ArrayList<>();
    private final ArrayList<String> disregardedMessages = new ArrayList<>();
    private final ArrayList<String> storedMessages = new ArrayList<>();
    private final ArrayList<String> messageHashes = new ArrayList<>();
    private final ArrayList<String> messageIDs = new ArrayList<>();

    // Method to populate arrays with test data
    public void loadTestData() {
        sentMessages.add("Did you get the cake?");
        sentMessages.add("It is dinner time!");
        storedMessages.add("Where are you? You are late! I have asked you to be on time.");
        storedMessages.add("Ok, I am leaving without you.");
        disregardedMessages.add("Yohoooo, I am at your gate.");

        messageHashes.add("00:1:DIDGETTHECAKE");
        messageHashes.add("00:4:ITDINNERTIME");
        messageHashes.add("00:2:WHWHEREAREYOU");
        messageHashes.add("00:5:OKLEAVINGWITHOUTYOU");
        messageHashes.add("00:3:YOIAMATYOURGATE");

        messageIDs.add("MSG001");
        messageIDs.add("MSG002");
        messageIDs.add("MSG003");
        messageIDs.add("MSG004");
        messageIDs.add("MSG005");
    }

    // a) Display sender and recipient (demo: using fixed recipients)
    public void displaySendersAndRecipients() {
        String[] recipients = {"+27834557896", "0838884567"};
        StringBuilder sb = new StringBuilder("Sent Messages:\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("Recipient: ").append(recipients[i]).append(" | Message: ").append(sentMessages.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // b) Display longest sent message
    public String displayLongestMessage() {
        String longest = "";
        for (String msg : sentMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        JOptionPane.showMessageDialog(null, "Longest message: " + longest);
        return longest;
    }

    // c) Search for message by ID
    public String searchByMessageID(String id) {
        int index = messageIDs.indexOf(id);
        if (index != -1) {
            String msg = (index < sentMessages.size()) ? sentMessages.get(index) : storedMessages.get(index - sentMessages.size());
            JOptionPane.showMessageDialog(null, "Message ID: " + id + "\nMessage: " + msg);
            return msg;
        } else {
            JOptionPane.showMessageDialog(null, "Message ID not found.");
            return null;
        }
    }

    // d) Search for all messages by recipient
    public void searchByRecipient(String recipient) {
        String[] recipients = {"+27834557896", "+27838884567", "+27834484567", "0838884567"};
        StringBuilder sb = new StringBuilder("Messages sent to " + recipient + ":\n");
        for (int i = 0; i < recipients.length; i++) {
            if (recipients[i].equals(recipient)) {
                if (i < sentMessages.size()) {
                    sb.append(sentMessages.get(i)).append("\n");
                } else {
                    sb.append(storedMessages.get(i - sentMessages.size())).append("\n");
                }
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // e) Delete message by message hash
    public void deleteMessageByHash(String hash) {
        int index = messageHashes.indexOf(hash);
        if (index != -1) {
            String deleted = (index < sentMessages.size()) ? sentMessages.remove(index) : storedMessages.remove(index - sentMessages.size());
            JOptionPane.showMessageDialog(null, "Message \"" + deleted + "\" successfully deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "Message hash not found.");
        }
    }

    // f) Display full report
    public void displayReport() {
        StringBuilder report = new StringBuilder("FULL SENT MESSAGE REPORT:\n\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            report.append("Message ID: ").append(messageIDs.get(i))
                    .append("\nMessage Hash: ").append(messageHashes.get(i))
                    .append("\nRecipient: (See Recipients Above)")
                    .append("\nMessage: ").append(sentMessages.get(i))
                    .append("\n----------------------\n");
        }
        JOptionPane.showMessageDialog(null, report.toString());
    }

    // Main method to test in NetBeans
    public static void main(String[] args) {
        MessageReport report = new MessageReport();
        report.loadTestData();
        report.displaySendersAndRecipients();
        report.displayLongestMessage();
        report.searchByMessageID("MSG001");
        report.searchByRecipient("+27838884567");
        report.deleteMessageByHash("00:4:ITDINNERTIME");
        report.displayReport();
    }
}