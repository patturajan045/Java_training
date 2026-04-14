import java.util.Scanner;

public class Program8 {
    
    public static void main ( String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your charater to vowel or consonant");

        char character = sc.next().charAt(0); 

        if( character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u'){

            System.out.println("your character is a vowel");

        }

        else{
            System.out.println("Your Character is a consonant");
        }
   
    sc.close();
    }

    
}
