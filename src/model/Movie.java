package model;

public class Movie {

    private int movieId;
    private String movieName;
    private String language;
    private int duration;
    private String genre;

    public Movie() {
    }

    public Movie(int movieId, String movieName, String language, int duration, String genre) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.duration = duration;
        this.genre = genre;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return movieId + "\t" + movieName + "\t" + language + "\t" + duration + "\t" + genre;
    }
}