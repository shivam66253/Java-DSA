package if_Else;
import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = sc.nextInt();
        if(num<0){
            System.out.println("not valid");
        }
        else if(num % 2==0){
            System.out.println("Even number");
        }else{
            System.out.println("odd number");
        }
    }
}
