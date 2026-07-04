package Array;


public class simple_two_D_Array {
    public static void main(String[] args) {

        // first method

        int TwoD[][] = new int[5][5];

        int i,j;

        for (i=0;i<5;i++) {

            for (j = 0; j < 5; j++) {

                TwoD[i][j] = j;

            }
        }
        for (i=0;i<5;i++){
            for (j=0;j<5;j++)
                System.out.print(TwoD[i][j] + " ");

            System.out.println();
        }
    }
}

        //second method

//        int row=5;
//        int column=5;
//        for (int i=0;i<row;i++) {
//            for (int j = 0; j < column; j++)
//                System.out.print(j + " ");
//            System.out.println();
//        }
//
//    }
//}
