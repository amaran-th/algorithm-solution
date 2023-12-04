package boj.silver.boj25631;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/25631">link</a>
 */
public class Main {

    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Map<Integer, Integer> matryosika = new HashMap<>();
        for(int i=0;i<N;i++){
            int size = Integer.parseInt(st.nextToken());
            matryosika.put(size, matryosika.getOrDefault(size,0 )+1);
        }
        System.out.println(matryosika.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()).get().getValue());
    }
}
