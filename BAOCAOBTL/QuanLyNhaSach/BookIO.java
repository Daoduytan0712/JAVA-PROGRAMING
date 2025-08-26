import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.List;

public class BookIO {
    private static final String FILE = "books.json";

    public static List<Book> loadBooks() {
        try (FileReader reader = new FileReader(FILE)) {
            return new Gson().fromJson(reader, new TypeToken<List<Book>>() {}.getType());
        } catch (Exception e) {
            return null;
        }
    }

    public static void saveBooks(List<Book> books) {
        try (FileWriter writer = new FileWriter(FILE)) {
            new Gson().toJson(books, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
