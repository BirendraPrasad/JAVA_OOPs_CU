package Statement;

public class Alphabet {
    public static void main(String[] args)
    {
//        int n = 5;
//
//        for (int i = 1; i <= n; i++) {
//            char ch = (i % 2 == 1) ? 'Z' : 'A';
//
//            for (int j = 1; j <= i; j++) {
//                System.out.print(ch + " ");
//            }
//            System.out.println();
//        }
//}
//}




        for (int i = 1; i <= 5; i++) {     // for (int i = 5; i >= 1; i--)
            for (int j = 1; j <= i; j++) {
                if (i % 2 == 0)

                    System.out.print("A");
                else
                    System.out.print("Z");
            }
            System.out.println( );
        }
    }
  }

