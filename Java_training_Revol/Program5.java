import java.util.Scanner;

public class Program5 {
    public static void main (String [] args){

        Scanner Number = new Scanner(System.in);

        System.out.println("Enter Your Number :");

        int num = Number.nextInt();
       
        if (num % 2 == 0){

            System.out.println("Your number is even number" + num);

        }

        else{

            System.out.println("Your Number is odd Number" + num);
        }

        Number.close();
    }
}
