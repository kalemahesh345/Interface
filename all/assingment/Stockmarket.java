class PriceFetcher extends Thread {
    public void run() {
        while (true) {
            System.out.println(" Fetching latest stock prices...");
            try { Thread.sleep(2000);
            } catch (InterruptedException e)
            {

            }
        }
    }
}

class TradeProcessor extends Thread {
    public void run() {
        while (true) {
            System.out.println(" Processing trades sell");
            try { Thread.sleep(3000); } catch (InterruptedException e) {}
        }
    }
}

class UIUpdater extends Thread {
    public void run() {
        while (true) {
            System.out.println(" Updating stock dashboard");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}

public class Stockmarket {
    public static void main(String[] args) {
        new PriceFetcher().start();
        new TradeProcessor().start();
        new UIUpdater().start();
    }
}
