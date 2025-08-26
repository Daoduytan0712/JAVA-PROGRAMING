import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.List;

public class StockImportIO {
    private static final String FILE = "stock_imports.json";

    public static void save(List<StockImport> list) {
        try (FileWriter fw = new FileWriter(FILE)) {
            new Gson().toJson(list, fw);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<StockImport> load() {
        try (FileReader fr = new FileReader(FILE)) {
            return new Gson().fromJson(fr, new TypeToken<List<StockImport>>(){}.getType());
        } catch (Exception e) {
            return null;
        }
    }
}
