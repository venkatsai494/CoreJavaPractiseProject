package solution.leetcode;

public class RemoveZerosInDecimalRepresentation {
    public static void main(String[] args) {
        RemoveZerosInDecimalRepresentation rz = new RemoveZerosInDecimalRepresentation();
        System.out.println(rz.removeZeros(102030)); // Output: 123
        System.out.println(rz.removeZeros(100200300)); // Output: 123
        System.out.println(rz.removeZeros(1)); // Output: 0
    }
    public long removeZeros(long n) {
        String s = String.valueOf(n).replace("0", "");
        return Long.parseLong(s);
    }
}
