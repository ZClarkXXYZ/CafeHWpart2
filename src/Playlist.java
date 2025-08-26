import java.util.ArrayList;

public interface Playlist {


    //add and remove songs from playlist ArrayList
    public void addSong(Song song);

    public void removeSong(Song song);


    //get Playlist Name
    public String getPlaylistName();

    //get Playlist Type
    public String getPlaylistType();


    //"Play" songs in the array list (it just prints each song's info as it "plays")
    public void playAllSongs();
}