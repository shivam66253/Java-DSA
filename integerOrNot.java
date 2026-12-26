package if_Else;
import java.util.Scanner;
public class integerOrNot {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        double n = sc.nextDouble();
        if(n - (int)n == 0) System.out.println("is an integer");
        else System.out.println("not an integer");
    }
}
