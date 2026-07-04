package Exception_handling.FileOperation;

import java.io.File;

public class check_filestatus {
    public static void main(String[] args) {

        String file_path = "writing_123.txt";

        // Create File object
        File file = new File(file_path);

        // Check if file exists
        if (file.exists()) {

            System.out.println("File exists at: " + file.getAbsolutePath());
            System.out.println("File path: " + file.getPath());

        } else {

            System.out.println("File does not exist.");
        }
    }
}
