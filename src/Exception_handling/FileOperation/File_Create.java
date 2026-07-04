package Exception_handling.FileOperation;

import java.io.File;
import java.io.IOException;

public class File_Create {
    public static void main(String[] args) throws IOException {

        // Creating a dummy file named dummy.txt using an absolute path
//        File nf = new File("C:\\Users\\asus\\IdeaProjects\\OOP_CU\\out\\production\\OOP_CU/Biru.txt");
        File nf = new File("C:\\file_operation/Birendra.txt");

        // Creating a dummy file named dummy_1.txt using a relative path
        File nf1 = new File("Birendra.txt");

        if (nf.createNewFile()) {
            System.out.println("File created");
        }

        if (nf1.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }
    }
}