public class Bitwise {
    public static void main(String[] args) {
        int a = 5; // 0101 in binary
        int b = 3; // 0011 in binary

        // Bitwise AND
        int andResult = a & b; // 0001 in binary
        System.out.println("Bitwise AND: " + andResult);

        // Bitwise OR
        int orResult = a | b; // 0111 in binary
        System.out.println("Bitwise OR: " + orResult);

        // Bitwise XOR
        int xorResult = a ^ b; // 0110 in binary
        System.out.println("Bitwise XOR: " + xorResult);

        // Bitwise NOT
        int notResult = ~a; // 1010 in binary (two's complement)
        System.out.println("Bitwise NOT: " + notResult);

        // Left Shift
        int leftShiftResult = a << 1; // 1010 in binary
        System.out.println("Left Shift: " + leftShiftResult);

        // Right Shift
        int rightShiftResult = a >> 1; // 0010 in binary
        System.out.println("Right Shift: " + rightShiftResult);

    }
}
