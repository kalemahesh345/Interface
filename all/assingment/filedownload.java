// File Download Manager Example
class Downloadfile extends Thread {
    String fileName;

    Downloadfile(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        System.out.println("Downloading file: " + fileName);
        try { Thread.sleep(1000);
        } catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Download complete: " + fileName);

}
}

public class filedownload {
    public static void main(String[] args) {

        Downloadfile f1=new Downloadfile("file1.zip");
        Downloadfile f2=new Downloadfile("file2.zip");
        Downloadfile f3=new Downloadfile("file3.zip");
        Downloadfile f4=new Downloadfile("file1.zip");
        f1.start();
        f2.start();
        f3.start();
        f4.start();

    }
}