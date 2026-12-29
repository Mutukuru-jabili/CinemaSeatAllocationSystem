package service;

import dao.MovieDAO;
import model.Movie;

public class MovieService {

    MovieDAO dao = new MovieDAO();

    public void addMovie(Movie movie) {

        dao.addMovie(movie);

    }

    public void displayMovies() {

        dao.viewMovies();

    }

}