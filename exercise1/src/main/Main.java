package main;

import entity.Movie;
import manager.MovieManager;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Lớp Main chứa menu và xử lí nhập / xuất, bắt ngoại lệ
 */

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static MovieManager movieManager = new MovieManager();

    public static void main(String[] args) {
        int choice;

        do {
            printMenu();
            choice = readInt("Lựa chọn: ", 1, 7);
            switch (choice){
                case 1 -> addMovie();
                case 2 -> updateMovie();
                case 3 -> deleteMovie();
                case 4 -> displayAllMovie();
                case 5 -> searchMovieByName();
                case 6 -> filterMovieByRating();
                case 7 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Nhập sai, vui lòng nhập lại!");
            }
        } while (choice != 7);
    }

    private static void printMenu(){
        System.out.println("\n============= QUẢN LÍ PHIM ==============");
        System.out.println("1. Thêm phim mới");
        System.out.println("2. Sửa phim theo ID");
        System.out.println("3. Xóa phim theo ID");
        System.out.println("4. Hiển thị danh sách phim");
        System.out.println("5. Tìm kiếm phim theo tên");
        System.out.println("6. Lọc phim có rating > 8.0");
        System.out.println("7. Thoát.");
    }

    // Hàm đọc số nguyên trong khoảng, xử lý lỗi nhập sai
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(scanner.nextLine());
                if (n >= min && n <= max) return n;
                System.out.printf("Nhập số từ %d đến %d!\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
            }
        }
    }

    // Hàm đọc double, xử lý ngoại lệ NumberFormatException
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số thực hợp lệ (ví dụ 7.5)!");
            }
        }
    }

    // Hàm đọc ngày tháng xử lí ngoại lệ DateTimeParseException
    private static LocalDate readDate(String prompt){
        while (true){
            System.out.println(prompt);
            try {
                return LocalDate.parse(scanner.nextLine());
            } catch (DateTimeParseException e){
                System.out.println("Lỗi: Ngày phải đúng định dạng yyyy-MM-dd");
            }
        }
    }

    // thêm phim mới, kiểm tra trùng id
    private static void addMovie(){
        String id;
        while (true){
            System.out.print("Nhập mã phim: ");
            id = scanner.nextLine().trim();
            if (movieManager.isExists(id)){
                System.out.println("Mã phim đã tồn tại! Vui lòng nhập mã khác");
            } else {
                break;
            }
        }
        System.out.print("Nhập tên phim: ");
        String title = scanner.nextLine().trim();
        System.out.print("Nhập đạo diễn: ");
        String director = scanner.nextLine().trim();
        LocalDate releaseDate = readDate("Nhập ngày phát hành (yyyy-MM-dd): ");
        double rate = readDouble("Nhập điểm đánh giá (0-10): ");

        Movie newMovie = new Movie(id, title, director, releaseDate, rate);
        movieManager.add(newMovie);
    }

    private static void updateMovie(){
            System.out.print("Nhập mã phim cần sửa: ");
            String id = scanner.nextLine().trim();
            if (!movieManager.isExists(id)){
                System.out.println("Không tìm thấy phim có ID này!");
                return;
            }
            System.out.print("Tên phim mới: ");
            String newTitle = scanner.nextLine().trim();
            System.out.print("Đạo diễn mới: ");
            String newDirector = scanner.nextLine().trim();
            LocalDate newReleaseDate = readDate("Ngày phát hành mới (yyyy-MM-dd): ");
            double newRate = readDouble("Nhập điểm đánh giá (0-10): ");
            Movie updateMovie = new Movie(id, newTitle, newDirector, newReleaseDate, newRate);
            movieManager.update(id, updateMovie);
        }
    private static void deleteMovie(){
        System.out.print("Nhập mã phim cần xóa: ");
        String id = scanner.nextLine().trim();
        movieManager.delete(id);
    }

    private static void displayAllMovie(){
        movieManager.display();
    }

    private static void searchMovieByName(){
        System.out.print("Nhập tên phim cần tìm: ");
        String name = scanner.nextLine();
        Movie found = movieManager.searchByName(name);
        if (found != null){
            System.out.println("Kết quả tìm thấy:");
            System.out.println(found);
        } else {
            System.out.println("Không tìm thấy phim này!");
        }
    }

    private static void filterMovieByRating(){
        System.out.println("----- Phim có rating lớn hơn 8 ------");
        List<Movie> result = movieManager.filterByRating(8.0);
        boolean found = false;
        for (Movie m : result){
            if (m.getRating() > 8.0){
                System.out.println(m);
                found = true;
            }
        }
        if (!found){
            System.out.println("Không có phim nào có rating > 8.0!");
        }
    }
}



