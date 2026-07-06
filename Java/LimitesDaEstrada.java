import java.util.Scanner;
import java.util.Locale;

public class LimitesDaEstrada{      
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        int PM , P;
        double AM, A;
        Scanner scan = new Scanner(System.in);
        PM = scan.nextInt();
        AM = scan.nextDouble();
        P = scan.nextInt();
        A = scan.nextDouble();

        if(PM < P){
            System.out.print("IMPEDIDO\n");
        }
        else if(AM < A){
            System.out.print("IMPEDIDO\n");
        }
        else{

        }
    }
}