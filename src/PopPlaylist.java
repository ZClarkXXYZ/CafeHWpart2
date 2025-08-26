import java.util.ArrayList;
import java.util.Scanner;

public class PopPlaylist implements Playlist{
    String name;
    ArrayList<Song> popPlaylist = new ArrayList<Song>();

    //default constructor
    public PopPlaylist() {
        this.name = "untitled";
    }

    //constructor
    public PopPlaylist(String name) {
        this.name = name;
    }

    //add and remove songs from playlist ArrayList
    public void addSong(Song song) {
        this.popPlaylist.add(song);
    }

    public void removeSong(Song song) {
        this.popPlaylist.remove(song);
    }


    //get Playlist Name
    public String getPlaylistName() {
        return(this.name);
    }

    //get Playlist Type
    public String getPlaylistType() {
        return("Pop");
    }

    //"Play" songs in the array list (it just prints each song's info as it "plays")
    public void playAllSongs() {
        Scanner scn = new Scanner(System.in);
        System.out.println("Play by mood? (y/n)");
        String input = scn.next();
        if (input.equals("y")) {

            ArrayList<String> moods = new ArrayList<String>();
            //find all mood types
            for (int i = 0; i < popPlaylist.size(); i++) {
                if (!(moods.contains(popPlaylist.get(i).getMood())) && !(popPlaylist.get(i).getMood().equals(""))) {
                    moods.add(popPlaylist.get(i).getMood());
                }
            }
            moods.add(""); //Add "no mood" at the end
            //go through again until all moods are listed in order
                for (String mood : moods) {
                    System.out.print ("Mood: ");
                    System.out.println (mood);

                    for (int i = 0; i < popPlaylist.size(); i++) {
                        if (popPlaylist.get(i).getMood().equals(mood)) {
                            popPlaylist.get(i).playSong();
                        }
                    }
                }
        }
        else { //Just play all songs
            for (int i = 0; i < popPlaylist.size(); i++) {
                popPlaylist.get(i).playSong();

            }
        }

    }

}
