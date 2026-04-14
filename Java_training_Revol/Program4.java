import java.util.Scanner;

public class Program4 {
    public static void main ( String [] args ){
     
        Scanner Num = new Scanner (System.in);

        System.out.println("Enter Your Number 1");

        int Num1 = Num.nextInt();

        System.out.println("Enter Your Number 2");

        int Num2 = Num.nextInt(); 

        System.out.println("Enter Your Number 3");

        int Num3 = Num.nextInt();

        if (Num1 > Num2 && Num1 > Num3){

            System.out.println("first Number is big number " + Num1);
        } 

        else if (Num2 > Num1 && Num2 > Num3 ){
           
            System.out.println("Second Numbe is big number " + Num2);
        }

        else{

            System.out.println("Third Number is big number " + Num3);
        }

        Num.close();
    }
}
