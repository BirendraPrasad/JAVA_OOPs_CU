package Statement;

public class patterm1 {
        public static void main(String[] args) {
            int start  = 555;
            int temp = start;

            for (int i = 1; i <= 5; i++) {

//                int temp = start;

                for (int j = 1; j <= i; j++) {
                    System.out.print(temp + " ");
                    temp -= 50;
                }

                System.out.println();

                start -= (i * 50);   // 🔥 key fix
            }
        }
}