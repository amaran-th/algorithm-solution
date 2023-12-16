package boj.gold.boj3151;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/3151">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st=new StringTokenizer(br.readLine());
        int[] scores = new int[N];
        for(int i=0;i<N;i++){
            scores[i]=Integer.parseInt(st.nextToken());
        }
        int[] sortedScores = Arrays.stream(scores).sorted().toArray();
        long result = 0L;
        for(int i=0;i<N-2;i++){
            if(sortedScores[i]>0) break;
            int start=i+1;
            int end = N-1;
            while(start<end){
                int s=1;
                int e=1;
                int current = sortedScores[i]+sortedScores[start]+sortedScores[end];
                if(current==0){
                    if(sortedScores[start]==sortedScores[end]) {
                        result+=(end-start+1)*(end-start)/2;
                        break;
                    }
                    while(start+1<end && sortedScores[start]==sortedScores[start+1]){
                        s++;
                        start++;
                    }
                    while(start<end-1 && sortedScores[end]==sortedScores[end-1]){
                        e++;
                        end--;
                    }
                    result += s*e;
                }
                if(current>0) end--;
                else start++;
            }
        }
        System.out.println(result);
    }

}
