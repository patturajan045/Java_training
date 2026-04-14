import java.util.Scanner;

public class Program9 {
    public static void main( String [] args ) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Number");

        int digit = sc.nextInt();

        if (digit >= 0 && digit <= 100){
            System.out.println("number is in range 100");
        }

        else{
            System.out.println("number is not in range 100");
        }

        sc.close();
    }
}
