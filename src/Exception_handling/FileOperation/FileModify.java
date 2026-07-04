package Exception_handling.FileOperation;
//
//import java.io.*;
//import java.util.Scanner;
//
//public class FileModify {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        try {
//            File file = new File("C:\\file_operation\\Birendra.txt");
//            // Read file content
//            BufferedReader br = new BufferedReader(new FileReader(file));
//            String line;
//            String content = "";
//
//            while ((line = br.readLine()) != null) {
//                content += line + "\n";
//            }
//            br.close();
//
//            System.out.println("Original Content:");
//            System.out.println(content);
//
//            // User input
//            System.out.print("Enter word to replace: ");
//            String oldWord = sc.nextLine();
//
//            System.out.print("Enter new word: ");
//            String newWord = sc.nextLine();
//
//            // Replace word
//            String modifiedContent = content.replace(oldWord, newWord);
//
//            // Write modified content into file
//            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
//            bw.write(modifiedContent);
//            bw.close();
//
//            // Display modified content
//            System.out.println("\nModified Content:");
//            System.out.println(modifiedContent);
//
//        }
//        catch (FileNotFoundException e) {
//            System.out.println("File not found.");
//        }
//        catch (IOException e) {
//            System.out.println("Error while reading/writing file.");
//        }
//        catch (Exception e) {
//            System.out.println("Unexpected Error: " + e.getMessage());
//        }
//
//        sc.close();
//    }
//}

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileReader;
import java.io.FileWriter;

public class FileModify
{
    public static void main(String[] args)
    {
        Scanner ob = new Scanner(System.in);

        try
        {
            File fl = new File("C:\\file_operation\\Birendra.txt");

            BufferedReader br =
                    new BufferedReader(new FileReader(fl));

            String line;
            String content = "";

            while((line = br.readLine()) != null)
            {
                content = content + line + "\n";
            }

            br.close();

            System.out.println("Original Content:");
            System.out.println(content);

            System.out.print("Enter word to replace: ");
            String oldWord = ob.nextLine();

            System.out.print("Enter new word: ");
            String newWord = ob.nextLine();

            content = content.replace(oldWord, newWord);

            FileWriter fw = new FileWriter(fl);
            fw.write(content);
            fw.close();

            System.out.println("Modified Content:");
            System.out.println(content);
        }
        catch(IOException e)
        {
            System.out.println("File Error");
        }
    }
}