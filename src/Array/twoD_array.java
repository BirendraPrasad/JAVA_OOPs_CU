package Array;

public class twoD_array {
    public static void main(String[] args) {

        // first method

        int TwoD[][] = new int[5][5];

        int i,j;
        int num=0;

        for (i=0;i<5;i++) {

            for (j = 0; j < 5; j++) {

                TwoD[i][j] = num;
                num++;
            }
        }
        for (i=0;i<5;i++){
            for (j=0;j<5;j++)

                System.out.print(TwoD[i][j] + " ");

            System.out.println();
        }
    }
}
