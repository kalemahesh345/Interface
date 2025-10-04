import java.util.Vector;
class ChatRoom {
    private Vector<String> messages = new Vector<>();
    // Method to add a message
    public void addMessage(String message) {
        messages.add(message);
        System.out.println(Thread.currentThread().getName() + " added: " + message);
    }
    // Method to display all messages
    public void displayMessages() {
        System.out.println("\n--- Chat History ---");
        for (String msg : messages) {
            System.out.println(msg);
        }
    }
}
class User extends Thread {
    private ChatRoom chatRoom;
    private String[] messagesToSend;
    public User(ChatRoom chatRoom, String userName, String[] messagesToSend) {
        super(userName);
        this.chatRoom = chatRoom;
        this.messagesToSend = messagesToSend;
    }
    @Override
    public void run() {
        for (String msg : messagesToSend) {
            chatRoom.addMessage(getName() + ": " + msg);
            try {
                Thread.sleep(100); // Simulate delay in sending messages
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class chathistory {
    public static void main(String[] args) {
        ChatRoom chatRoom = new ChatRoom();
        String[] user1Messages = {"Hello!", "How are you?", "I'm learning Java."};
        String[] user2Messages = {"Hi!", "I'm good.", "Vectors are thread-safe!"};
        String[] user3Messages = {"Hey everyone!", "Let's code.", "This is fun."};
        User user1 = new User(chatRoom, "User1", user1Messages);
        User user2 = new User(chatRoom, "User2", user2Messages);
        User user3 = new User(chatRoom, "User3", user3Messages);
// Start threads
        user1.start();
        user2.start();
        user3.start();
        try {
// Wait for all users to finish
            user1.join();
            user2.join();
            user3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
// Display the chat history
        chatRoom.displayMessages();
    }
}