package Statement;

//public class PatternGenerator {
//    public static void main(String[] args) {
//        int num = 1;
//        char x = 'a';
//        for (int i = 1; i <=5 ; i++) {
//            System.out.print(" $ ");
//
//            for (int j = 1; j <= i; j++) {
//                if (i % 2 != 0) {
//                    System.out.print(x);
//                    x++;
//                }
//               else {
//                System.out.print(num);
//                num++;
//               }
//
//             if (j<i){
//                 System.out.print(" $$ ");
//             }
//             else {
//                 System.out.print(" $ ");
//             }
//            }
//            System.out.println();
//        }
//    }
//}

public class PatternGenerator {
    public static void main(String[] args) {
        char currentLetter = 'a';
        int currentNumber = 1;

        // Loop through 5 rows
        for (int i = 1; i <= 5; i++) {
            System.out.print("$ ");

            // Loop to print elements in each row
            for (int j = 1; j <= i; j++) {
                if (i % 2 != 0) {
                    // Odd rows print letters
                    System.out.print(currentLetter);
                    currentLetter++;
                } else {
                    // Even rows print numbers
                    System.out.print(currentNumber);
                    currentNumber++;
                }

                // Print separating or closing dollar signs
                if (j < i) {
                    System.out.print(" $$ ");
                } else {
                    System.out.print(" $");
                }
            }
            // Move to the next line
            System.out.println();
        }
    }
}