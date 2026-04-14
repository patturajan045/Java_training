import java.util.Scanner;

public class Program7 {
    public static void main (String args []){
       
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Year");

        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 == 0 ) || (year % 400 == 0)){
            System.out.println("it is an leap Year");
        }

        else {
            System.out.println("it is not an leap Year");
        }

        sc.close();

    }
}
