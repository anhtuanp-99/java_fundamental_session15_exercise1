package manager;

import entity.Movie;

import java.util.ArrayList;
import java.util.List;

/**
 * MovieManager quản lí danh sách các đối tượng Movie, implement IManager<Movie>
 * Sử dụng ArrayList để lưu trữ
 */

public class MovieManager implements IManager<Movie> {
    private List<Movie> movies;

    public MovieManager(){
        movies = new ArrayList<>(); // khởi tạo ArrayList cụ thể
    }

    @Override
    public void add(Movie item) {
        movies.add(item);
        System.out.println("Đã thêm phim: " + item.getTitle());
    }

    @Override
    public void update(String id, Movie newMovie) {
        for (int i = 0; i < movies.size(); i++){
            if (movies.get(i).getId().equals(id)){
                movies.set(i, newMovie);
                System.out.println("Cập nhật thành công phim có ID: " + id);
                return;
            }
        }
        System.out.println("Không tìm thấy phim có ID: " + id);
    }

    @Override
    public void delete(String id) {
        for (int i = 0; i < movies.size(); i++){
            if (movies.get(i).getId().equals(id)){
                movies.remove(i);
                System.out.println("Đã xóa phim có ID: " + id);
                return;
            }
        }
        System.out.println("Không tìm thấy phim có ID: " + id);
    }

    @Override
    public void display() {
        if (movies.isEmpty()){
            System.out.println("Danh sách phim trống!");
            return;
        }
        System.out.println("================== DANH SÁCH PHIM ====================");
        for (Movie m : movies){
            System.out.println(m);
        }
        System.out.println("------------------------------------------------------");
    }

    @Override
    public Movie searchByName(String name){
        for (Movie m : movies){
            if (m.getTitle().toLowerCase().contains(name.toLowerCase())){
                return m; // trả về phim đầu tiên tìm thấy
            }
        }
        return null; // Không tìm thấy
    }

    @Override
    public List<Movie> filterByRating(double minRating){
        List<Movie> result = new ArrayList<>();
        for (Movie m : movies){
            if (m.getRating() > minRating) {
                result.add(m);
            }
        }
        return result;
    }

    // Phương thức kiểm tra id đã tồn tại hay chưa (để tránh trùng khi thêm mới)
    public boolean isExists(String id){
        for (Movie m : movies){
           if (m.getId().equals(id)) return true;
        }
        return false;
    }

}
