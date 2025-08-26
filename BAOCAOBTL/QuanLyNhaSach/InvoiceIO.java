import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.List;

public class InvoiceIO {
    private static final String FILE = "invoices.json";

    public static void save(List<Invoice> list) {
        try (FileWriter fw = new FileWriter(FILE)) {
            new Gson().toJson(list, fw);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Invoice> load() {
        try (FileReader fr = new FileReader(FILE)) {
            return new Gson().fromJson(fr, new TypeToken<List<Invoice>>(){}.getType());
        } catch (Exception e) {
            return null;
        }
    }
}
