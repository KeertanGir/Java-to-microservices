package MovieDirectoryApplication;

public class Movies {

    private Long id;
    private String title;
    private double rating;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if(id <= 0){
            throw new IllegalArgumentException("Id is Not valid to set") ;
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {

        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Name is not valid");
        }
        this.title = title;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {

        if(rating < 0.0 || rating > 5.0 ){
            throw new IllegalArgumentException("Rating not valid rate between 0.0 to 5.0");
        }

        this.rating = rating;
    }
}
