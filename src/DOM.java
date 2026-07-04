import java.util.Scanner;

public class DOM {
        void calendar() {

            int m, year, months, day;

            Scanner s = new Scanner(System.in);

            System.out.print("Enter the number of days: ");
            m = s.nextInt();

            year = m / 365;
            m = m % 365;

            System.out.println("No. of years: " + year);

            months = m / 30;
//            m = m % 30;

            System.out.println("No. of months: " + months);

            day = m % 30;

            System.out.println("No. of days: " + day);
        }
    }

    class Year {

        public static void main(String args[]) {

            DOM d = new DOM();

            d.calendar();
        }
    }