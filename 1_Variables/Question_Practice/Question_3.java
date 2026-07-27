package Question_Practice;
import java.util.*;

public class Question_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Price of pencil");
        float pencil = sc.nextFloat();

        System.out.println("Enter the Price of pen");
        float pen = sc.nextFloat();

        System.out.println("Enter the Price of eraser");
        float eraser = sc.nextFloat();

        float sum = pencil + pen + eraser;
        float gst = (sum*18)/100;
        float total = sum + gst;

        System.out.println("Your total will be:"+ sum);
        System.out.println("Your gst will be:"+ gst);
        System.out.println("Your total amount payable will be:"+ total);

        sc.close();

    }
}
