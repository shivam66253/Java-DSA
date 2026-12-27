package if_Else;
import java.util.Scanner;
public class SpCp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter cp: ");
        double cp = sc.nextDouble();
        System.out.println("enter sp: ");
        double sp = sc.nextDouble();
        double rem = sp - cp;
        double loss = cp-sp;
        double pr = rem/cp * 100;
        double ls = loss/cp * 100;
        if (rem > 0) {
            System.out.println("profit of : "+ rem);
            System.out.println("profit of percent : "+ pr );
        }else if(rem==0){
            System.out.println("no profit no loss");
        } else {
            System.out.println("loss of : "+ -rem);
            System.out.println("loss of percent : "+ ls);
        }

    }
}