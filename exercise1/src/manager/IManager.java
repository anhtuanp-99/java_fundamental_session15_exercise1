package manager;

import java.util.List;

public interface IManager<T> {
    void add(T item);
    void update(String id, T item);
    void delete(String id);
    void display();
    T searchByName(String name);
    List<T> filterByRating(double minRating);
}
