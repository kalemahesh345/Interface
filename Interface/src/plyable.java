
interface Playable {
    void play();
}


class Football implements Playable {
    public void play() {

        System.out.println("Playing Football...");
    }
}


class Volleyball implements Playable {
    public void play()
    {
        System.out.println("Playing Volleyball...");
    }
}


class Basketball implements Playable {
    public void play()
    {
        System.out.println("Playing Basketball...");
    }
}


public class plyable {
    public static void main(String[] args) {
        Playable sport;

        sport = new Football();
        sport.play();

        sport = new Volleyball();
        sport.play();

        sport = new Basketball();
        sport.play();
    }
}
