package Question_Practice;
import java.util.*;

// Area of Square

public class Question_2 {
    public static void main(String[] args) {
        System.out.println("Enter the side of Square");

        Scanner sc = new Scanner(System.in);

        int side = sc.nextInt();

        int area = side * side;

        System.out.println("The area of the Square is:" + area);

        sc.close();

    }
    
}
