package factorysystem;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FILE_NAME = "workers.dat";

    public static void saveWorkers(ArrayList<Worker> workers) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(workers);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Worker> loadWorkers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList<Worker>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
