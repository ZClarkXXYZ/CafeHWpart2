import java.util.ArrayList;

public class Playlist {
    String name;
    ArrayList<Song> songs = new ArrayList<Song>();
    String playlistType;

    //default constructor
    public Playlist() {
        this.name = "untitled";
        this.playlistType = "";
    }

    //constructor
    public Playlist(String name) {
        this.name = name;
        this.playlistType = "";
    }


    //add and remove songs from playlist ArrayList
    public void addSong(Song song) {
        this.songs.add(song);
    }
    public void removeSong(Song song) {
        this.songs.remove(song);
    }

    //get Playlist Name
    public String getPlaylistName() {
        return(this.name);
    }
    //get Playlist Type
    public String getPlaylistType() {
        return(this.playlistType);
    }

    //"Play" songs in the array list (it just prints each song's info as it "plays")
    public void playAllSongs() {
        for (int i = 0; i < this.songs.size(); i++) {
            System.out.print(i);
            System.out.print(": ");
            this.songs.get(i).playSong();
        }
    }
    /*

    //A potentially useful function, but not sure if I want to add it, and probably would need a better method anyway.
    public Song getSongFromIndex(int i) {
        try {
            return (songs.get(i));
        } catch (Exception e) {
            //return default empty Song if out of range or is empty
            return (new Song());
        }
    }

     */

    //Potential additional methods: playlistSongsAmount,playlistTotalDuration
}
