import java.util.Scanner;

public class Program14 {
    public static void main (String [] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Number to print n value");

        int num = sc.nextInt();

        for (int i = 1; i <= num ; i ++){
          
           System.out.println("number form n value : " + i);
        }

        sc.close();
    }
}
