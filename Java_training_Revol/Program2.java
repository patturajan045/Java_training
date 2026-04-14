import java.util.Scanner;

public class Program2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Your String:");

        String name = input.nextLine();

        System.out.println("Hello " + name);

        input.close();
    }
}