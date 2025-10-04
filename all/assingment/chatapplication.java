// Simple Chat-like Message Sender & Receiver using Threads
class MessageReceiver extends Thread {
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Receiving message...");

            try { Thread.sleep(500);

            } catch (InterruptedException e) {}
        }
    }
}

class MessageSender extends Thread {
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Sending message...");
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
    }
}

public class chatapplication {
    public static void main(String[] args) {

        new MessageReceiver().start();
        new MessageSender().start();
    }
}