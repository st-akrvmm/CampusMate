package utilities;

import java.io.*;
import java.util.*;

public class FileManager {

    private static final String FOLDER = "data";

    public FileManager() {
        new File(FOLDER).mkdirs();
    }

    public void saveRecords(String fileName, List<String> records)
            throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FOLDER + "/" + fileName))) {

            for (String record : records) {
                writer.write(record);
                writer.newLine();
            }
        }
    }

    public List<String> loadRecords(String fileName)
            throws IOException {

        List<String> records = new ArrayList<>();
        File file = new File(FOLDER + "/" + fileName);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                records.add(line);
            }
        }

        return records;
    }

    public boolean fileExists(String fileName) {
        return new File(FOLDER + "/" + fileName).exists();
    }
}