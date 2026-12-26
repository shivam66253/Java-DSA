package if_Else;
import java.util.Scanner;
public class greaterAreaOrPerimeter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter length: ");
        int l = sc.nextInt();
        System.out.print("enter breadth: ");
        int b = sc.nextInt();
        int area = l*b;
        int per = 2*(l+b);
        if(area>per){
            System.out.println("Area of rectangle is greater");
        }else{
            System.out.println("perimeter of rectangle is greater");
        }
    }
}
