package JAVA.DAY4;

public class Main {
    public static void main(String[] args){
        int a = 10;
        double b = a;
        long c = a;

        System.out.println("a: " +a);
        System.out.println("b: " +b);
        System.out.println("c: " +c);

        // Narrowing 
        short d = (short) c;
        System.out.println("d: " +d);
        char e = (char) a;
        System.out.println("e: " +e);
    }
    
}
