package Exception_handling.FileOperation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class File_Reading {
    public static void main(String[] args) {

        try {
            String file_Path = "writing_123.txt";

            // Create FileReader and BufferedReader
            FileReader reader = new FileReader(file_Path);
            BufferedReader bufferedReader = new BufferedReader(reader);

            // Read and print the file content
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            // Close resources
            bufferedReader.close();
            reader.close();

        } catch (IOException e) {
            System.err.println("Error reading from the file: " + e.getMessage());
        }
    }
}
