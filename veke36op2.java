import java.util.Scanner;

public class veke36op2 {
    public static void main(String[] args){

        Scanner d = new Scanner(System.in);

        for(int i = 1; i <= 10;) {
            IO.println("Poengsum studenten har oppnådd:   ");

            int b = d.nextInt();

            if (90 <= b && b <= 100) {
                IO.println("Studenten får karakter A");
                i++;
            }
            if (80 <= b && b <= 89) {
                IO.println("Studenten får karakter B");
                i++;
            }
            if (60 <= b && b <= 79) {
                IO.println("Studenten får karakter C");
                i++;
            }
            if (50 <= b && b <= 59) {
                IO.println("Studenten får karakter D");
                i++;
            }
            if (40 <= b && b <= 49) {
                IO.println("Studenten får karakter E");
                i++;
            }
            if (0 <= b && b <= 39) {
                IO.println("Studenten får karakter F");
                i++;
            }
            if (100 < b || b < 0) {
                IO.println("Poengsum er ikke mulig");
            }
        }
    d.close();
     }
}
