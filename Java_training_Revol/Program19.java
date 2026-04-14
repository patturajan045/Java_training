import java.util.Scanner;

public class Program19 {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your number to identify prime or not");

        int num = sc.nextInt();

        boolean flag = true;

        if (num <= 1){
            flag = false;
        }

        else if(num >= 2){
            for (int i = 2; i <= num / 2; i ++){
                if(num % i == 0){
                    flag = false;
                    break;
                }
            }
        }

        if(flag){
            System.out.println("Your number is Prime Number");
        }

        else{
            System.out.println("Your NUmber is not Prime Number");
        }

        sc.close();

    }
}
