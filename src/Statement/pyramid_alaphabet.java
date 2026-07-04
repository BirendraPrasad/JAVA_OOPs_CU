package Statement;

public class pyramid_alaphabet {
    public static void main(String[] args) {
    int n = 5;
    char x = 'a';  //a

        for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print(x + " ");
            //  if(x=='a')break;     //  ye line use in choose you
            // x--;
            x='a'+1;
        }

        System.out.println();
    }
}

}
