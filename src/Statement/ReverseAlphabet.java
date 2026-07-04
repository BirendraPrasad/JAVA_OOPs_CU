package Statement;

public class ReverseAlphabet {

        public static void main(String[] args) {
            int n = 6;  // 1,2,......
            char x = 'a';  //a


            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(x + " ");
                    if(x=='a')
                        break;     //  ye line use in choose you
                    x--;

                }

                System.out.println();
            }
        }

}
