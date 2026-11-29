package solution.leetcode;

import java.util.Arrays;

public class FlippingAnImage {
    public static void main(String[] args) {
        FlippingAnImage fai = new FlippingAnImage();
        System.out.println(Arrays.deepToString(fai.flipAndInvertImage(new int[][]{{1,1,0},{1,0,1},{0,0,0}})));
        System.out.println(Arrays.deepToString(fai.flipAndInvertImage(new int[][]{{1,1,0,0},{1,0,0,1},{0,1,1,1},{1,0,1,0}})));
    }
    public int[][] flipAndInvertImage(int[][] image) {
        int [][]result = new int[image.length][image[0].length];
        for(int i = 0; i<image.length; i++){
            int j = image[0].length-1;
            int k = 0;
            while(k<image[0].length && j>=0){
                result[i][k] = image[i][j]^1;
                k++;
                j--;
            }
        }
        return result;
    }
}
