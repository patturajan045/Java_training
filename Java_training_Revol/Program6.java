import java.util.Scanner;

public class Program6 {
 
    public static void main (String [] args){

        Scanner Number = new Scanner(System.in);

        System.out.println("Enter Your Number");

        int num = Number.nextInt();

        if (num > 0){
            System.out.println("Your number is positive number");
        }

        else if (num < 0){
            System.out.println("Your Number is negative number");
        }

        Number.close();
    }
}
