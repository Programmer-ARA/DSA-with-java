import java.util.*;

public class _6_Sum_of_2_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number");
        int num1 = sc.nextInt();
        
        System.out.println("Enter second Number");
        int num2 = sc.nextInt();

        System.out.printf("Sum of the numbers is: %d%n", num1 + num2);

        sc.close();
    }
}
