package MyGenerator;

import java.io.*;

public class IdGenerator {

    private static final String FILE_PATH = "src/main/resources/data/id_generator.txt";
    private int counter;

    private static final IdGenerator INSTANCE = new IdGenerator();

    private IdGenerator() {
        loadCounter();
    }

    public static IdGenerator getInstance() {
        return INSTANCE;
    }

    private void loadCounter() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line = reader.readLine();
            if (line != null) {
                counter = Integer.parseInt(line.trim());
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void saveCounter() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(String.valueOf(counter));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized int generateId() {
        int id = counter++;
        saveCounter();
        return id;
    }
}
