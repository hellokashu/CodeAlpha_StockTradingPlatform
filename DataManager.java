import java.io.*;

public class DataManager {

    private static final String FILE_PATH =
            "data/trading_data.dat";

    // SAVE DATA
    public static void saveData(AppData data) {

        File directory = new File("data");

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(FILE_PATH))) {

            output.writeObject(data);

            System.out.println("Data saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // LOAD DATA
    public static AppData loadData() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(FILE_PATH))) {

            AppData data = (AppData) input.readObject();

            System.out.println("Data loaded successfully!");

            return data;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading data: " + e.getMessage());

            return null;
        }
    }
}