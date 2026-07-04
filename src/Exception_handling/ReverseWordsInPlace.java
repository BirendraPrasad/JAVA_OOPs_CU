package Exception_handling;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ReverseWordsInPlace {

    // Function to reverse each word
    static String reverseString(String str) {

        String[] words = str.split(" ");
        String rev = "";

        for (int i = 0; i < words.length; i++) {

            StringBuffer sb = new StringBuffer(words[i]);

            rev = rev + sb.reverse().toString();
//            rev = rev + " ";
            rev+=" ";
        }

        return rev;
    }

    public static void main(String[] args) {

        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter the text string:");

        String str;

        try {
            str = br.readLine();
        }
        catch (Exception e) {
            System.out.println("Error reading input");
            return;
        }

        String rev = reverseString(str);

        System.out.println("The reverse of the string word by word is:\n");
        System.out.println(rev);
    }
}