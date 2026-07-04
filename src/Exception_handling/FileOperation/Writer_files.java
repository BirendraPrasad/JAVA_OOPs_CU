package Exception_handling.FileOperation;


import java.io.FileWriter;
import java.io.IOException;

public class Writer_files {
    public static void main(String[] args) {

        try {
            // Specify the file path
            String filePath = "writing_123.txt";

            // Create FileWriter object
            FileWriter writer = new FileWriter(filePath);

            // Write content to the file
            writer.write("You are trying to write some content to the files under file handling in Java:\n");
            writer.write("I AM the God; God is Greater");

            // Close the writer
            writer.close();

            System.out.println("The specified content has been written successfully.");

        } catch (IOException e) {
            System.err.println("Error writing to the file: " + e.getMessage());
        }
    }
}
