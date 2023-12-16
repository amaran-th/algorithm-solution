package boj.gold.boj15989;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @see <a href="https://www.acmicpc.net/problem/15989">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        int[][] dp = new int[10001][3];
        dp[1]=new int[]{1,0,0};
        dp[2]=new int[]{1,1,0};
        dp[3]=new int[]{2,0,1};
        for(int i=4;i<=10000;i++){
            dp[i]=new int[]{
                    dp[i-1][0]+dp[i-1][1]+dp[i-1][2],
                    dp[i-2][1]+dp[i-2][2],
                    dp[i-3][2]
            };
        }
        for(int i=0;i<T;i++){
            int n = Integer.parseInt(br.readLine());
            System.out.println(dp[n][0]+dp[n][1]+dp[n][2]);
        }
    }

}
