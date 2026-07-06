import java.util.Scanner;

public class Senha2 {
    public static void main (String[] args){
        String S;
        double a, b, c, d;
        Scanner scan = new Scanner(System.in);
        S = scan.next();
        String[] partes = S.split("");
        a = Double.parseDouble(partes[0]);
        b = Double.parseDouble(partes[1]);
        c = Double.parseDouble(partes[2]);
        d = Double.parseDouble(partes[3]);

        if(a == b || a == c || a == d || b == c || b == d || c == d){
            System.out.println("NAO");
        }
        else{
            System.out.println("SIM");
        }
    }
}
