package MovieDirectoryApplication;

import java.util.ArrayList;
import java.util.Scanner;

public class MovieDirectory {

    static ArrayList<Movies> movies = new ArrayList();
    static Scanner sc = new Scanner(System.in);

    static void main() {

        int choice = 0;


        do{
            showMenu();
            try {
                choice = Integer.parseInt(sc.nextLine());
            }catch (NumberFormatException e){
                System.out.println(e.getMessage());
            }
            handleChoice(choice);

        }while(choice != 4);
    }

    static void showMenu(){

        System.out.println("1 :- Show Movies ");
        System.out.println("2 :- Add Movie ");
        System.out.println("3 :- Remove Movie ");
        System.out.println("4 :- Exit");
        System.out.println("Enter Your choice : ");

    }

    static void handleChoice(int choice){
        switch (choice){

            case 1 -> showMovies();
            case 2 -> addMovie();
            case 3 -> removeMovie();
            case 4 -> System.out.println("Thank you for Using Movie Directory");
            default -> System.out.println("Invalid Choice. Enter Any Correct Choice");
        }
    }

    static void showMovies(){
        if(movies.isEmpty()){
            System.out.println("No any Movies are Still Added");
        }
        movies.forEach(movie -> {
            System.out.println("Movie Title : "+ movie.getTitle() + " - Rating  "+ movie.getRating() + " - id : "+ movie.getId() );
        });
    }

    static void addMovie(){
        System.out.println( "Id no : "+ (movies.size()+1) );
        System.out.print("Enter Movie name : " );
        String name = sc.nextLine();
        System.out.print("Enter Ratining of it : ");
        double rating = 0.0;
        try{
            rating = Double.parseDouble(sc.nextLine());
        }catch (NumberFormatException e){
            System.out.println("Number Should be Acceptable" + e.getMessage());
        }
        Movies newMovie = new Movies();
        try {
            newMovie.setId((long) movies.size()+1);
            newMovie.setTitle(name);
            newMovie.setRating(rating);

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        movies.add(newMovie);
    }

    static void removeMovie(){
        System.out.print("Enter The Movie Id To Remove Movie : ");
        Long id = 0l;
        Movies found;
        try{
            id = Long.parseLong(sc.nextLine());
            long finalid = id;
            found = movies.stream().filter(movies1 -> movies1.getId() == finalid).findFirst().orElseThrow(() -> new RuntimeException("Not Found"));
            if(movies.remove(found)){
                System.out.println("Movie Removed Successfully");
            }else {
                System.out.println("Something Went Wrong");
            }
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
        }catch (RuntimeException ex){
            System.out.println(ex.getMessage());
        }





    }

}
