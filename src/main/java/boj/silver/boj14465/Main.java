package boj.silver.boj14465;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/14465">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        boolean[] trafficLights = new boolean[N+1];
        for(int i=0;i<B;i++){
            int broken = Integer.parseInt(br.readLine());
            trafficLights[broken]=true;
        }
        int result = B;
        for(int i=1;i<=N-K+1;i++){
            int count = 0;
            for(int j=i;j<i+K;j++){
                if(trafficLights[j]) count++;
            }
            result = Math.min(result, count);
        }
        System.out.println(result);
    }
}
