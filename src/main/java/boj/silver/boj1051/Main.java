package boj.silver.boj1051;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/1051">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        char[][] square = new char[N][M+1];
        for(int i=0;i<N;i++){
            square[i]= br.readLine().toCharArray();
        }
        int maxSize = Math.min(N, M);
        for(int i=maxSize;i>0;i--){
            for(int j=0;j<=N-i;j++){
                for(int k=0;k<=M-i;k++){
                    char value = square[j][k];
                    if(square[j+i-1][k] == value && square[j][k+i-1] == value && square[j+i-1][k+i-1] == value){
                        System.out.println(i*i);
                        return;
                    }
                }
            }
        }

    }

}
