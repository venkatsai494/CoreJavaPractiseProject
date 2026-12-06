package solution.leetcode;

public class DigitFrequencyScore {
    public static void main(String[] args) {
        DigitFrequencyScore f = new DigitFrequencyScore();
        System.out.println(f.digitFrequencyScore(122));
        System.out.println(f.digitFrequencyScore(101));
    }
    public int digitFrequencyScore(int n) {
        int result = 0;
        while(n>0){
            result = result + n%10;
            n = n/10;
        }
        return result;
    }
}
