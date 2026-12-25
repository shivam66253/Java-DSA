package if_Else;
import java.util.Scanner;
public class absoluteValue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int num = sc.nextInt();
        if(num<0) num = -num;
        System.out.println(num);
    }
}
