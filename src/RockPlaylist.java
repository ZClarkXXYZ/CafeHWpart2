import java.util.ArrayList;
import java.util.Scanner;

public class RockPlaylist implements Playlist{
    String name;
    ArrayList<Song> rockPlaylist = new ArrayList<Song>();

    //default constructor
    public RockPlaylist() {
        this.name = "untitled";
    }

    //constructor
    public RockPlaylist(String name) {
        this.name = name;
    }

    //add and remove songs from playlist ArrayList
    public void addSong(Song song) {
        this.rockPlaylist.add(song);
    }

    public void removeSong(Song song) {
        this.rockPlaylist.remove(song);
    }


    //get Playlist Name
    public String getPlaylistName() {
        return(this.name);
    }

    //get Playlist Type
    public String getPlaylistType() {
        return("Rock");
    }


    //"Play" songs in the array list (it just prints each song's info as it "plays")
    public void playAllSongs() {
        Scanner scn = new Scanner(System.in);
        System.out.println("Play by mood? (y/n)");
        String input = scn.next();
        if (input.equals("y")) {

            ArrayList<String> moods = new ArrayList<String>();
            //find all mood types
            for (int i = 0; i < rockPlaylist.size(); i++) {
                if (!(moods.contains(rockPlaylist.get(i).getMood())) && !(rockPlaylist.get(i).getMood().equals(""))) {
                    moods.add(rockPlaylist.get(i).getMood());
                }
            }
            moods.add(""); //Add "no mood" at the end
            //go through again until all moods are listed in order
            for (String mood : moods) {
                System.out.print ("Mood: ");
                System.out.println (mood);

                for (int i = 0; i < rockPlaylist.size(); i++) {
                    if (rockPlaylist.get(i).getMood().equals(mood)) {
                        rockPlaylist.get(i).playSong();
                    }
                }
            }
        }
        else { //Just play all songs
            for (int i = 0; i < rockPlaylist.size(); i++) {
                rockPlaylist.get(i).playSong();

            }
        }

    }
}
