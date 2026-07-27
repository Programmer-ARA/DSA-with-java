public class _11_TypePromotion {
    public static void main(String[] args) {
        // Rule-1: Automatically Promotes each byte, short, char to int.
        char a ='a';
        char b = 'b';

        System.out.println(b-a);

        // Rule-2: If operand is long, float or double the whole expression is converted to highest datatype.
        int c = 10;
        float d = 22.25f;
        double e = 30;
        long f = 27;

        System.out.println(c+d+e+f);

        // IMPORTANT
        byte g = 125;
        // g = g *2 // WRONG beacouse after multiplication it is converted in int.
        g = (byte) (g*2);

        System.out.println(g);

    }
}
