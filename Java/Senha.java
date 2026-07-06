import java.util.Scanner;
public class Senha {
    public static void main(String[] args){
        String S;
        Double a, b, c, d;
        Scanner scan = new Scanner(System.in);
        S = scan.next();
        String[] partes = S.split ("");
        a = Double.parseDouble(partes[0]);
        b = Double.parseDouble(partes[1]);
        c = Double.parseDouble(partes[2]);
        d = Double.parseDouble(partes[3]);
        if(a == 0 || b == 0 || c == 0 || d == 0){
            System.out.println("NAO");
        }
        else{
            System.out.println("SIM");
        }

    }
}
