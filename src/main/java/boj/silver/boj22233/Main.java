package boj.silver.boj22233;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

/**
 * @see <a href="https://www.acmicpc.net/problem/22233">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Set<String> keywords = new HashSet<>();
        for(int i=0;i<N;i++){
            keywords.add(br.readLine());
        }
        for(int i=0;i<M;i++){
            st=new StringTokenizer(br.readLine(),",");
            while(st.hasMoreTokens()){
                keywords.remove(st.nextToken());
            }
            System.out.println(keywords.size());
        }
    }

}
