import java.util.Scanner;

public class SimpleCalculator {
    
    public static void main(String [] args){
      
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Number 1");

        int num1 = sc.nextInt();

        System.out.println("Enter Your Number 2");

        int num2 = sc.nextInt();

        System.out.println("Enter Your Operator to calculate two number :");

        int symbol = sc.next().charAt(0);

        if (symbol == '+'){
            System.out.println("Result =" + (num1 + num2));
        }

        else if(symbol == '-'){
            System.out.println("Result = " + (num1 - num2));
        }

        else if(symbol == '*'){
            System.out.println("Result =" + (num1 * num2));
        }

        else if(symbol == '/'){

            if (num2 != 0){
                System.out.println("Result =" + (num1 / num2));
            }
        }

        else {
            System.out.println("Your operator is valid");
        }

    
    sc.close();

    }
    
}
