import java.util.Scanner;
import java.util.InputMismatchException;
class ErrorHandling {
    public static void main(String args[]) {
        try {
            Scanner sc=new Scanner(System.in);
            
            System.out.print("enter the numer :");
            int num=sc.nextInt();
            int a = 2 / 0; // This will throw ArithmeticException
            System.out.println(a);
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch (InputMismatchException e){
            System.out.println("input is not valid");
        }
    }
}
