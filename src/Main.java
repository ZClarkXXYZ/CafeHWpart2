public class Main {
    public static void main(String[] args) {
        User user = new User();

        //SONGS, 5 for each playlist, multiple moods
        Song song1 = new Song("AA", "Yellow", 3.2, "Sad");
        Song song2 = new Song("BB", "Green", 6.2, "Sad");
        Song song3 = new Song("CC", "Blue", 1.2, "Sad");
        Song song4 = new Song("DD", "Pink", 3.2, "Happy");
        Song song5 = new Song("EE", "Red", 4.2, "Happy");

        Song song6 = new Song("Er", "14", 9.1, "Chill");
        Song song7 = new Song("Erb", "14", 4.1, "Chill");
        Song song8 = new Song("Erv", "15", 1.1, "Sad");
        Song song9 = new Song("Ert", "15", 3.1, "Happy");
        Song song10 = new Song("Ery", "16", 3.1, "Happy");

        Song song11 = new Song("Re", "Po", 1.4, "");
        Song song12 = new Song("Ree", "Mo", 2.4, "");
        Song song13 = new Song("Be", "Ho", 2.4, "Sad");
        Song song14 = new Song("Bee", "Do", 2.4, "");
        Song song15 = new Song("Bre", "Wo", 1.4, "Happy");

        //Add Songs to playlist
        user.createPlaylist("Pops", "Pop");
        Playlist popPlaylist = user.getPlaylistFromIndex(0);;
        popPlaylist.addSong(song1);
        popPlaylist.addSong(song2);
        popPlaylist.addSong(song3);
        popPlaylist.addSong(song4);
        popPlaylist.addSong(song5);

        user.createPlaylist("Rocks", "Rock");
        Playlist rockPlaylist = user.getPlaylistFromIndex(1);;
        rockPlaylist.addSong(song6);
        rockPlaylist.addSong(song7);
        rockPlaylist.addSong(song8);
        rockPlaylist.addSong(song9);
        rockPlaylist.addSong(song10);

        user.createPlaylist("jazzs", "Jazz");
        Playlist jazzPlaylist = user.getPlaylistFromIndex(2);;
        jazzPlaylist.addSong(song11);
        jazzPlaylist.addSong(song12);
        jazzPlaylist.addSong(song13);
        jazzPlaylist.addSong(song14);
        jazzPlaylist.addSong(song15);



        // Now get user input on playing each playlist
        popPlaylist.playAllSongs();
        rockPlaylist.playAllSongs();
        jazzPlaylist.playAllSongs();
    }
}