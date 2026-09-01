import java.util.Scanner;

public class veke36op3 {
    public static void main(String[] args){

        Scanner d = new Scanner(System.in);

        IO.println("Heltall større enn null:  ");

        int n = d.nextInt();

        int n1 = 1;

        for(int i = 1;i <=n; i++){
            n1 = n1 * i;
        }
        IO.println("n! =  " + n1);
    }
}
