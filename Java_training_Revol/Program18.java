import java.util.Scanner;

public class Program18 {
    public static void main(String [] args){
         

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your num");

        int num = sc.nextInt();

        int a = 0 , b = 1;

        System.out.println("Fibonacci series:");

        for(int i = 1; i <= num ; i ++){

            System.out.println(a + " ");

            int next = a + b;

            a = b ;

            b = next;
        }
        sc.close();
    }
}
