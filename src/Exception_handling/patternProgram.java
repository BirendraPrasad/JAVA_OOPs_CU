package Exception_handling;

import java.io.BufferedReader;
import java.io.InputStreamReader;

    public class patternProgram {

        public static void main(String[] args) {

            BufferedReader br =new BufferedReader(new InputStreamReader(System.in));

            int n;

            try {

                System.out.print("Enter the number of rows: ");
                n = Integer.parseInt(br.readLine());

            }
            catch (Exception e) {

                System.out.println("Invalid Input");
                return;
            }

            // Pattern printing
            for (int i = 1; i <= n; i++) {

                for (int j = 1; j <= i; j++) {

                    System.out.print("#" + i  + "*" +" ");
                }
                System.out.println();
            }
        }
    }

