package solution.leetcode;

import java.util.Arrays;

public class FindWordsThatCanBeFormedByCharacters {
    public static void main(String[] args) {
        FindWordsThatCanBeFormedByCharacters obj = new FindWordsThatCanBeFormedByCharacters();
        System.out.println(obj.countCharacters(new String[]{"cat","bt","hat","tree"}, "atach"));
        System.out.println(obj.countCharacters(new String[]{"hello","world","leetcode"}, "welldonehoneyr"));
    }
    public int countCharacters(String[] words, String chars) {
        int sum = 0;
        int[] charArr = new int[26];
        for(char c: chars.toCharArray()){
            charArr[c-'a']++;
        }
        for(String word: words){
            if(wordCanBeFormedByCharacters(word, charArr)){
                sum = sum + word.length();
            }
        }
        return sum;
    }
    public boolean wordCanBeFormedByCharacters(String word, int[] arr){
        int [] temp = Arrays.copyOf(arr, arr.length);
        for(int i = 0; i<word.length(); i++){
            if(temp[word.charAt(i) - 'a']>0){
                temp[word.charAt(i) - 'a']--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
