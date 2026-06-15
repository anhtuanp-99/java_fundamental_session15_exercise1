package entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Movie {
    private String id;   // mã phim (duy nhất)
    private String title;   // tên phim
    private String director;    // đạo diễn
    private LocalDate releaseDate;  // ngày phát hành
    private double rating;  // đánh giá (0-10)

    // Constructor không tham số
    public Movie(){}

    // Constructor có tham số
    public Movie(String id, String title, String director, LocalDate releaseDate, double rating){
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    // Getter và Setter


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // Định dạng ngày để hiển thị (yyyy-MM-dd)
    public String getFormattedDate(){
        return releaseDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public String toString(){
        return String.format("ID: %s | Tiêu đề: %s | Đạo diễn: %s | Ngày phát hành: %s | Rating: %.1f",
                id, title, director, getFormattedDate(), rating);
    }
}
