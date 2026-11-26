package solution.leetcode;

public class Largest3SameDigitNumberInString {
    public static void main(String[] args) {
        Largest3SameDigitNumberInString obj = new Largest3SameDigitNumberInString();
        System.out.println(obj.largestGoodInteger("6777133339"));
        System.out.println(obj.largestGoodInteger("2300019"));
        System.out.println(obj.largestGoodInteger("42352338"));
    }
    public String largestGoodInteger(String num) {
        boolean isPresent = false;
        int max = 0;
        for(int i = 2; i<num.length(); i++){
            if(num.charAt(i)==num.charAt(i-1) && num.charAt(i)==num.charAt(i-2)){
                isPresent = true;
                max = Math.max(num.charAt(i)-'0', max);
            }
        }
        if(isPresent) return max+""+max+max;
        else return "";
    }
}
