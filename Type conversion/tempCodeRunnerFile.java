public class Conversion {
    public static void main(String[] args) {
        byte b = 90;
        System.out.println("Byte value: " + b);
        int i;
        i = b;
        System.out.println("Convert value to int: " + i);

        System.out.println("------------------------------------");

        int k = 300;
        System.out.println("Int value: " + k);

        byte j;
        j = (byte) k;
        System.out.println("Convert int value to byte: " + j);
    }
}