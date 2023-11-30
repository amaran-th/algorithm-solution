package boj.gold.boj13164;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @see <a href="https://www.acmicpc.net/problem/13164">link</a>
 * fail
 */
public class Main {

    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        long[] children = new long[N];
        List<Edge> edges = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            children[i]=Integer.parseInt(st.nextToken());
            if(i>0){
                edges.add(new Edge(i-1,children[i]-children[i-1]));
            }
        }
        List<Long> realEdgeIndexes = edges.stream()
                        .sorted(Comparator.comparing(edge->edge.cost))
                        .map(edge->edge.cost)
                        .collect(Collectors.toList())
                .subList(0, N-K);
        long cost=0;
        for(int i=0;i<realEdgeIndexes.size();i++){
            cost+=realEdgeIndexes.get(i);
        }
        System.out.println(cost);
    }

}

class Edge{
    int index;
    long cost;

    public Edge(int index, long cost){
        this.index=index;
        this.cost=cost;
    }
}
