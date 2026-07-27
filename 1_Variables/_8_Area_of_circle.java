import java.util.*;

public class _8_Area_of_circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle:\t");
        float r = sc.nextFloat();

        
        float area = (22/7f) * r * r;

        System.out.printf("The area of cirle is: %f%n", area);
    
        sc.close();
    }
}
