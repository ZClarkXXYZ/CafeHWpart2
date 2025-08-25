public class Song {
    String title;
    String artist;
    double duration; //in minutes

    //In Playlist.java, there is "playAllSongs()," but it isn't clear what that means.
    public void playSong() {
        System.out.print("Played " + this.title + " by " + this.artist + " for ");
        System.out.print(this.duration);
        System.out.println(" min");
    }

    //default constructor
    public Song() {
        this.title = "no title";
        this.artist = "unknown";
        this.duration = 0.0;
    }
    //Constructor
    public Song(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return(this.title);
    }
    public String getArtist() {
        return(this.artist);
    }
    public double getDuration() {
        return(this.duration);
    }

}

