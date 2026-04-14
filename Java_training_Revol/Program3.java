import java.util.Scanner;

public class Program3 {
    public static void main ( String [] args ){
        
        Scanner Num = new Scanner(System.in);

        System.out.println("Enter Your Number 1 :");

        int num1 = Num.nextInt();

        System.out.println("Enter Your number 2");

        int num2 = Num.nextInt();

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);
 
        Num.close();
    }
}
