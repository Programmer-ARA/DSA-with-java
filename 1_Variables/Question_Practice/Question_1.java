package Question_Practice;
import java.util.*;

// Average of 3 Numbers

public class Question_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        float average = (float)(num1 + num2 + num3)/3;

        System.out.printf("The Average of the numbers will be:%f", average);

        sc.close();
    }
}
