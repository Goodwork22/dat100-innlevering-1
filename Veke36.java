import java.util.Scanner;

public class Veke36 {
    public static void main(String[] args){

        Scanner t = new Scanner(System.in);

        IO.println("Hvor mye du har tjent i år:   ");

        double b = t.nextInt();
        double p = 0;

        if(226100 <= b && b <= 318300){
            p = 0.017;
        }
        if(318301 <= b && b <= 725050){
            p = 0.04;
        }
        if(725051 <= b && b <= 980100){
            p = 0.137;
        }
        if(980101 <= b && b <= 1467200){
            p = 0.168;
        }
        if(1467201 <= b){
            p = 0.178;
        }
double e = 0;
        if (b >= 226100) {
            e = (b - 226100) * p;
        }
        IO.println("Du skal betale  " + e + "kr i trinnskatt");

        t.close();
    }
}