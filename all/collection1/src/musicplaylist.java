

import java.util.*;

public class musicplaylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> songs = new LinkedList<>();

        System.out.print("Enter number of songs to add: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter song name: ");
            songs.add(sc.nextLine());
        }

        System.out.println("Playlist: " + songs);

        if (!songs.isEmpty()) {
            System.out.println("Now playing: " + songs.get(0));
        }

        System.out.print("Enter song name to remove: ");
        String removeSong = sc.nextLine();
        songs.remove(removeSong);
        System.out.println("After removal: " + songs);

        System.out.print("Enter song name to search: ");
        String searchSong = sc.nextLine();
        if (songs.contains(searchSong)) {
            System.out.println("Song found!");
        } else {
            System.out.println("Song not found!");
        }

        sc.close();
    }
}
