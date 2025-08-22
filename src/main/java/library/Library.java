package library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Library {

    HashMap<Integer, Book> storage = new HashMap<>();
    int newId = 1;

    public void addBook(String title, String author) {
        Book book = new Book(newId, author, title);
        storage.put(newId, book);
        newId++;
    }

    public Book getBook(int id) {
        return storage.get(id);
    }

    public List<Book> getAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean removeBook(int id) {
        if (!storage.containsKey(id)) {
            return false;
        }
        storage.remove(id);
        return true;
    }

}
