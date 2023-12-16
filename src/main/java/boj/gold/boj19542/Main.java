package boj.gold.boj19542;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/19542">link</a>
 */
public class Main {
    private static List<Integer>[] tree;
    private static int count=0;
    private static int S;
    private static int D;
    private static int[] depth;
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());
        // 자식 노드의 최대 깊이가 D 미만인 노드는 제거=>나머지 노드들 내에서 DFS 돌림->방문횟수가 구하고자 하는 값.
        // 자료구조를 어떤 걸 써야 할까
        // 1. 자식노드 깊이 할당 -> 여기서는 유방향 그래프
        // 2. 이동거리 구하기 -> 여기서는 무방향 그래프
        tree = new ArrayList[N+1];
        depth = new int[N+1];

        for(int i=0;i<=N;i++){
            tree[i]=new ArrayList<>();
        }
        for(int i=0;i<N-1;i++){
            st = new StringTokenizer(br.readLine());
            int x= Integer.parseInt(st.nextToken());
            int y= Integer.parseInt(st.nextToken());
            tree[x].add(y);
            tree[y].add(x);
        }
        markDepth(S,0);
        for(int i=1;i<=N;i++){
            if(depth[i]>=D && i!=S) count++;
        }
        System.out.println(count*2);
    }

    private static int markDepth(int index, int parent){
        // 자식노드의 최대 깊이 반환
        if(index!=S && tree[index].size()==1){
            depth[index] = 0;
            return 0;
        }
        for(int node : tree[index]){
            if(node == parent) continue;
            depth[index] = Math.max(depth[index], markDepth(node, index)+1);
        }
        return depth[index];
    }

}