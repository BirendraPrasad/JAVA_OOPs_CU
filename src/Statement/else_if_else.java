// Write a programm to computer commission who have reached > 5000 sales 2.5

package Statement;

public class else_if_else {
    static int sales=5000;
    static int commission= 1000;

    public static void main(String[] args) {
        if (sales>5000){
            commission*=2.5;
            System.out.println("Value of commission is:" +commission);
        }
        else if (sales > 1000 && sales<=5000) {
            System.out.println("Value of commission is:" +commission);
        }
        else {
            System.out.println("you have not achieved target:");
        }
    }
}
