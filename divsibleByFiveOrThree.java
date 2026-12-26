package if_Else;

import java.util.Scanner;

public class divsibleByFiveOrThree{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%5==0 && n%3==0){
            System.out.println("Div by both 5 and 3");
        }else if(n%3 == 0){
            System.out.println("Div by 3");
        }else if(n%5==0){
            System.out.println("Div by 5");
        }else{
            System.out.println("not div by 5 or 3");
        }
    }

}
