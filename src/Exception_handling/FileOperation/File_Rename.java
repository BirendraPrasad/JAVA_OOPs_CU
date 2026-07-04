package Exception_handling.FileOperation;

import java.io.File;

public class File_Rename {
    public static void main(String[] args) {

        // 1. Specify the current file and the new name/path
        File oldFilename = new File("C:\\file_operation\\example1");
        File newFilesname = new File("C:\\file_operation\\example123");

        // 2. Use the renameTo() method
        boolean fileRenamed = oldFilename.renameTo(newFilesname);

        // 3. Check if the operation was successful
        if (fileRenamed) {
            System.out.println(oldFilename + " renamed to " + newFilesname);
        } else {
            System.out.println("Renaming " + oldFilename + " to " + newFilesname + " failed.");
        }
    }
}