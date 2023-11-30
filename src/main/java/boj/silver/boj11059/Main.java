package boj.silver.boj11059;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @see <a href="https://www.acmicpc.net/problem/11059">link</a>
 */
public class Main {
    private static String input;
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        input = br.readLine();
        int result = 0;
        for(int i=0;i<input.length();i++){
            int max = 0;
            for(int j=i;j<i+(input.length()-i)/2;j++){
                if(isCriNum(i, j)) max = (j-i+1)*2;
            }
            result=Math.max(result, max);
        }
        System.out.println(result);

    }
    private static boolean isCriNum(int start, int end){
        int length=end-start+1;
        int left = 0;
        int right = 0;
        for(int i=start;i<=end;i++){
            left+=input.charAt(i);
            right+=input.charAt(i+length);
        }
        return left==right;
    }

}
