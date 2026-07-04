package Array;

public class Arithmetic_Array {
    public static void main(String[] args) {

        //create two matrices
        int a[][]={ {2,4,3},{3,6,6},{8,6,2} };
        int b[][]= { {4,5,3},{3,1,5},{6,5,3} };

        //

        int c[][]=new int [3][3];  // 3 rows & 3 columns

        // addition of 2 matrices

        System.out.println( "Addition");

        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                c[i][j]=a[i][j] + b[i][j];
                System.out.print(c[i][j] +" ");
            }
            System.out.println( );
        }


        //  substraction of 2 matrices

        System.out.println( );

        System.out.println("substraction");

        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                c[i][j]=a[i][j] - b[i][j];
                System.out.print(c[i][j] +" ");
            }
            System.out.println( );
        }

        //Multiplication of 2 matrices

        System.out.println( );

        System.out.println("Multiplication");

        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                c[i][j]=a[i][j] * b[i][j];
                System.out.print(c[i][j] +" ");
            }
            System.out.println( );
        }
    }
}
