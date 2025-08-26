public class Song {
    String title;
    String artist;
    double duration; //in minutes
    String mood;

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
        this.mood = "";
    }
    //Constructor
    public Song(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.mood = "";
    }

    //Constructor, added mood
    public Song(String title, String artist, double duration, String mood) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.mood = mood;
    }

    //get methods
    public String getTitle() {
        return(this.title);
    }
    public String getArtist() {
        return(this.artist);
    }
    public double getDuration() {
        return(this.duration);
    }

    //get mood
    public String getMood() {
        return(this.mood);
    }
}

