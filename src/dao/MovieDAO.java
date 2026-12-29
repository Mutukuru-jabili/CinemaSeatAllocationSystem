package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import model.Movie;

public class MovieDAO {

    public void addMovie(Movie movie) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO movies(movie_name,language,duration,genre) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, movie.getMovieName());
            ps.setString(2, movie.getLanguage());
            ps.setInt(3, movie.getDuration());
            ps.setString(4, movie.getGenre());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Movie Added Successfully");
            }

        } catch(Exception e) {

            System.out.println(e);
        }

    }

    public void viewMovies() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM movies";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("-----------------------------------------------");
            System.out.println("ID\tNAME\tLANGUAGE\tDURATION\tGENRE");
            System.out.println("-----------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("movie_id") + "\t" +
                        rs.getString("movie_name") + "\t" +
                        rs.getString("language") + "\t" +
                        rs.getInt("duration") + "\t\t" +
                        rs.getString("genre"));

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }

}