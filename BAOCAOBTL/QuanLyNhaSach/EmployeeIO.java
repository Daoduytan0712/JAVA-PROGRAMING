import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.List;

public class EmployeeIO {
    private static final String FILE = "employees.json";

    public static void save(List<Employee> list) {
        try (FileWriter fw = new FileWriter(FILE)) {
            new Gson().toJson(list, fw);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Employee> load() {
        try (FileReader fr = new FileReader(FILE)) {
            return new Gson().fromJson(fr, new TypeToken<List<Employee>>() {}.getType());
        } catch (Exception e) {
            return null;
        }
    }
}
