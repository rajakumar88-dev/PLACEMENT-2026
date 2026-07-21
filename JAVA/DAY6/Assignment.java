

public class Assignment {
    public static void main(String[] args) {
        int x= 5;
        int y = 10;

        // Assignment operator
        x = y; // x is now 10
        System.out.println("x after assignment: " + x);// 10

        // Compound assignment operator
        x += 5; // x is now 15  
        System.out.println("x after += 5: " + x); // 15
        x -= 3; // x is now 12
        System.out.println("x after -= 3: " + x); // 12
        x *= 2; // x is now 24
        System.out.println("x after *= 2: " + x); // 24
        x /= 4; // x is now 6
        System.out.println("x after /= 4: " + x); // 6
        x %= 5; // x is now 1
        System.out.println("x after %= 5: " + x); // 1

        // Bitwise assignment operator
        x &= 3; // x is now 1
        System.out.println("x after &= 3: " + x); // 1

        // Bitwise AND assignment 
        x &=3; // x is now 1
        System.out.println("x after &= 3: " + x); // 1

        // Bitwise OR assignment
        x |= 2; // x is now 3
        System.out.println("x after |= 2: " + x); // 3

        // Bitwise XOR assignment
        x ^= 1; // x is now 2
        System.out.println("x after ^= 1: " + x); // 2

        // Left shift assignment
        x <<= 1; // x is now 4
        System.out.println("x after <<= 1: " + x); // 4
        // Right shift assignment
        x >>= 1; // x is now 2
        System.out.println("x after >>= 1: " + x); // 2
        
    }
}