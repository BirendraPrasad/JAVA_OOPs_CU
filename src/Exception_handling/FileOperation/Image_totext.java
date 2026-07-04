package Exception_handling.FileOperation;

import java.io.FileInputStream;
import java.io.IOException;

class Image_totext {
    public static void main(String[] args) {
        // Specify the image file path
        String imagePath = "D:\\download.jpeg";

        try {
            // Read the content of the image file into a byte array
            FileInputStream fis = new FileInputStream(imagePath);
            byte[] content = fis.readAllBytes();
            fis.close();

            // Display the content in hexadecimal format
            displayHexContent(content);

        } catch (IOException e) {
            System.err.println("Error reading the image file: " + e.getMessage());
        }
    }

    private static void displayHexContent(byte[] content) {
        // Display the content in hexadecimal format
        for (int i = 0; i < content.length; i++) {
            System.out.printf("%02x ", content[i]);

            // Add a newline after every 16 bytes for better readability
            if ((i + 1) % 32 == 0) {
                System.out.println();
                System.out.println();
            }
        }
    }
}