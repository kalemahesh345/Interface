
class PlayerMovement extends Thread {
    public void run() {
        while (true) {
            System.out.println("Player is moving");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println();
            }
        }
    }
}

class ChatSystem extends Thread {
    public void run() {
        while (true) {
            System.out.println("Chat system running");
            try { Thread.sleep(2000);
            } catch (InterruptedException e) {

            }
        }
    }
}


class ScoreUpdater extends Thread {
    public void run() {
        int score = 0;
        while (true) {
            score += 10;
            System.out.println("Score: " + score);
            try { Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }
    }
}


class EnemyAI extends Thread {
    public void run() {
        while (true) {
            System.out.println("Enemy is thinking...");
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {}
        }
    }
}

// Thread for Game Timer
class GameTimer extends Thread {
    public void run() {
        int seconds = 0;
        while (true) {
            System.out.println("Time: " + seconds + "s");
            seconds++;
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

public class Onlinegame {
    public static void main(String[] args) {

        PlayerMovement p1=new PlayerMovement ();
        p1.start();

        ChatSystem cs=new ChatSystem();
        cs.start();

        ScoreUpdater scoreup=new ScoreUpdater();
        scoreup.start();

        EnemyAI EA=new EnemyAI();
        EA.start();

        GameTimer GT= new GameTimer();
        GT.start();
    }
}
