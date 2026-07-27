import java.util.*;

public class _7_Product_of_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number:\t");
        int num1 = sc.nextInt();

        
        System.out.print("Enter Second number:\t");
        int num2 = sc.nextInt();

        System.out.printf("The product of the number is: %d%n", num1*num2);
    
        sc.close();
    }
}
