package solution.leetcode;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReplaceWords {
    public static void main(String[] args) {
        ReplaceWords rw = new ReplaceWords();
        System.out.println(rw.replaceWords(Arrays.asList("cat","bat","rat"), "the cattle was rattled by the battery"));
        System.out.println(rw.replaceWords(Arrays.asList("a","b","c"), "aadsfasf absbs bbab cadsfafs"));
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        String [] arr = sentence.split(" ");
        dictionary.sort(Comparator.comparingInt(String::length));
        String [] temp = new String[arr.length];
        for(int i = 0; i<arr.length; i++){
            for(String s: dictionary){
                if(arr[i].startsWith(s)){
                    temp[i] = s;
                    break;
                }
                temp[i] = arr[i];
            }
        }
        StringBuilder sb = new StringBuilder();
        for(String s: temp){
            sb.append(s).append(" ");
        }
        return sb.toString().trim();
    }
}
