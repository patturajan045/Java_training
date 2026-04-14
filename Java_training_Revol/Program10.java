import java.util.Scanner;

public class Program10 {
    public static void main( String [] args){
       
        Scanner sc = new Scanner(System.in);

        System.out.println("Grade System");

        System.out.println("Enter Your Mark to identify Your grade");

        int mark = sc.nextInt();

        if(mark > 90){
            System.out.println("Your Grade is O+");
        }
        else if (mark > 80){
            System.out.println("Your Grade is A+");
        }
        else if (mark > 70){
            System.out.println("Your Grade is B+");
        }
        else if(mark > 60){
            System.out.println("Your Grade is B");
        }
        else if(mark > 50){
            System.out.println("Your Grade is C");
        }
        sc.close();
    }
}
