public class Main {
    public static void main(String[] args) {
        User user = new User();

        /* For second parameter, "type" is a string, but if it is anything other than Rock, Jazz, Pop,
            it defaults to a default typeless playlist. */
        user.createPlaylist("test1", "");
        Song song1 = new Song("Hello Every", "George", 2.5);
        Song song2 = new Song("Hey Moon", "Rally", 12.5);

        user.addSongToPlaylist(user.getPlaylistFromIndex(0), song1);
        user.addSongToPlaylist(user.getPlaylistFromIndex(0), song2);

        user.getPlaylistFromIndex(0).playAllSongs();
        System.out.println("");

        user.removeSongFromPlaylist(user.getPlaylistFromIndex(0), song2);
        user.getPlaylistFromIndex(0).playAllSongs();

        user.createPlaylist("My Rocks", "Rock");
        user.createPlaylist("Popping", "Pop");
        user.createPlaylist("Ahh Jazz", "Jazz");

        System.out.println("");
        user.listAllPlaylists();
        user.deletePlaylist(user.getPlaylistFromIndex(1));
        System.out.println("");
        user.listAllPlaylists();
    }
}