package boj.silver.boj17127;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/17127">link</a>
 */
public class Main {
    private static int[] trees;
    private static int N;
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        StringTokenizer st=new StringTokenizer(br.readLine());
        trees = new int[N];
        for(int i=0;i<N;i++){
            trees[i] = Integer.parseInt(st.nextToken());
        }
        int result = 0;
        for(int i=0;i<N-3;i++){
            for(int j=i+1;j<N-2;j++){
                for(int k=j+1;k<N-1;k++){
                    result = Math.max(result, calc(i, j, k));
                }
            }
        }
        System.out.println(result);
    }
    private static int calc(int i, int j, int k){
        int result = 0;
        int group = 1;
        for(int a=0;a<=i;a++){
            group *=trees[a];
        }
        result+=group;
        group = 1;
        for(int a=i+1;a<=j;a++){
            group *=trees[a];
        }
        result+=group;
        group = 1;
        for(int a=j+1;a<=k;a++){
            group *=trees[a];
        }
        result+=group;
        group = 1;
        for(int a=k+1;a<N;a++){
            group *=trees[a];
        }
        result+=group;
        return result;
    }
}
