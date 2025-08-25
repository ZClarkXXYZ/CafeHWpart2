import java.util.ArrayList;

public class User {
    String username;
    ArrayList<Playlist> playlists = new ArrayList<Playlist>();

    public void createPlaylist(String name, String type) {
        Playlist playlist;
        if (type.equals("Pop")) {
            playlist = new PopPlaylist(name);
        }
        else if (type.equals("Rock")) {
            playlist = new RockPlaylist(name);
        }
        else if (type.equals("Jazz")) {
            playlist = new JazzPlaylist(name);
        }
        else {
            playlist = new Playlist(name);
        }
        playlists.add(playlist);
    }

    public void deletePlaylist(Playlist playlist) {
        playlists.remove(playlist);
    }

    public void addSongToPlaylist(Playlist playlist, Song song) {
        playlist.addSong(song);
    }

    public void removeSongFromPlaylist(Playlist playlist, Song song) {
        playlist.removeSong(song);
    }

    public void listAllPlaylists() {
        for (int i = 0; i < playlists.size(); i++) {
            System.out.print(i);
            System.out.println(": " + playlists.get(i).getPlaylistName() + ", " + playlists.get(i).getPlaylistType());
        }
    }


    //I don't know if I want these or not

    // Another extra function I added so I might use later
    public Playlist getPlaylistFromIndex(int i) {
        try {
            return (playlists.get(i));
        }
        catch(Exception e){
            //return default empty playlist if out of range or is empty
            return(new Playlist());
        }
    }



}
