package boj.silver.boj17503;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @see <a href="https://www.acmicpc.net/problem/17503">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        List<Alchole> alcholes = new ArrayList<>();
        for(int i=0;i<K;i++){
            st = new StringTokenizer(br.readLine());
            int v = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            alcholes.add(new Alchole(v, c));
        }
        List<Alchole> sortedAlcholes = alcholes.stream()
                .sorted(Comparator.comparing(alchole -> alchole.c))
                .collect(Collectors.toList());
        PriorityQueue<Alchole> pq = new PriorityQueue<>(Comparator.comparing(alchole -> alchole.v));
        int sum = 0;
        for(int i=0;i<N;i++){
            Alchole alchole = sortedAlcholes.get(i);
            pq.add(alchole);
            sum+=alchole.v;
        }
        for(int i=N;i<=K;i++){
            if(sum>=M){
                System.out.println(pq.stream().mapToInt(alchole->alchole.c).max().getAsInt());
                return;
            }
            if(i==K) break;
            sum-=pq.poll().v;
            Alchole al = sortedAlcholes.get(i);
            pq.add(al);
            sum+=al.v;
        }
        System.out.println(-1);
    }

}

class Alchole{
    int v;
    int c;

    public Alchole(int v, int c){
        this.v=v;
        this.c=c;
    }
}
