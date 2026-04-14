import java.util.Scanner;

public class Program13 {
    public static void main ( String [] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your String");
        
        String str = sc.nextLine();

        int left = 0;

        int right = str.length() -1;

        boolean flag = true;

        while (left <= right){
            if(str.charAt(left) != str.charAt(right)){
                
                flag = false;

                break;
            }

            left ++;
            right --;
        }

        if(flag){
            System.out.println("Your string is palindrome");
        }
        else{
            System.out.println("Your String is not palindrome");
        }

    sc.close();
    }
}
