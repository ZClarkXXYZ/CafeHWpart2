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
        else  {
            playlist = new JazzPlaylist(name);
        }
        this.playlists.add(playlist);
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

    public Playlist getPlaylistFromIndex(int i) {
        return(playlists.get(i));
    }


}