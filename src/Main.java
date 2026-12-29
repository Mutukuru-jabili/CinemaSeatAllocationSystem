import java.util.Scanner;

import model.Movie;
import service.MovieService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieService service = new MovieService();

        while(true) {

            System.out.println("\n====== CINEMA SEAT ALLOCATION ======");

            System.out.println("1. Add Movie");
            System.out.println("2. View Movies");
            System.out.println("3. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                Movie movie = new Movie();

                sc.nextLine();

                System.out.print("Movie Name : ");
                movie.setMovieName(sc.nextLine());

                System.out.print("Language : ");
                movie.setLanguage(sc.nextLine());

                System.out.print("Duration : ");
                movie.setDuration(sc.nextInt());

                sc.nextLine();

                System.out.print("Genre : ");
                movie.setGenre(sc.nextLine());

                service.addMovie(movie);

                break;

            case 2:

                service.displayMovies();

                break;

            case 3:

                System.out.println("Thank You");

                System.exit(0);

            default:

                System.out.println("Invalid Choice");

            }

        }

    }

}