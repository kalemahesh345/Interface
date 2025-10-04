
import java.util.ArrayList;
//import java.util.LinkedList;
import java.util.Scanner;

public class music {
    public static void main(String[] args){
        ArrayList<String> playlist = new ArrayList<>();
        playlist.add("song1");
        playlist.add("song2");
        playlist.add("song3");
        int i=1;
        while  (true){
            System.out.println(" "+
                    "1.Add new Song to the playlist\n"+
                    "2.Remove Song when a user deletes them\n"+
                    "3.Move to the next or previous song easily"+
                    "4.Search for a  song by its title\n"+
                    "5.Display the current song playlist in order\n"+
                    "6.exit");
            System.out.println("Enter the opration you want to perform.");
            Scanner sc=new Scanner(System.in);
            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    System.out.println("Enter the song to add in plyalist");
                    String newSong = sc.nextLine();
                    playlist.add(newSong);
                    System.out.println("Song added Sucessfully: " +playlist);
                    break;
                case 2:
                    System.out.println("Enter the number which we want to remove ");
                    String song=sc.nextLine();
                    playlist.remove(song);
                    System.out.println(playlist);
                    break;
                case 3:

                    System.out.println("Current song is" + playlist.get(i));
                    System.out.println("Want to change song please option according \n1.next \n 2.prev");
                    int pos = sc.nextInt();
                    switch (pos){
                        case 1:
                            i=i=1;
                            System.out.println("Song change to "+ playlist.get(i));
                        case 2:
                            i=i-1;
                            System.out.println("Song change to you want to search");



                    }


                case 4:
                    System.out.print("Enter the song you want to search: ");
                    String s=sc.nextLine();
                    for(String songs:playlist){
                        if(songs==s){
                            System.out.println("song founded");
                            System.out.println(songs);
                        }
                    }

                case 5:
                    System.out.println(playlist);

            }


        }
    }
}

