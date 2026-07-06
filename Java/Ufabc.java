import java.util.Scanner;
public class Ufabc{
    public static void main(String[] args){
        char con;
        Scanner scan = new Scanner(System.in);
        con = scan.next().charAt(0);
        con = Character.toUpperCase(con);
        if(con != 'A'){
            System.out.println('A');
        }
        else{
            System.out.println('F');
        }
    }
}