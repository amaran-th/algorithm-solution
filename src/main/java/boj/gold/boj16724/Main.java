package boj.gold.boj16724;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/16724">link</a>
 */
public class Main {
    private static List<Integer>[] graph;
    private static boolean[] visit;
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        char[][] map = new char[N][M+1];
        graph = new ArrayList[N*M];
        visit = new boolean[N*M];
        for(int i=0;i<N;i++){
            map[i]= br.readLine().toCharArray();
        }
        for (int i=0;i<N*M;i++){
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(map[i][j]=='U') {
                    graph[i*M+j].add((i-1)*M+j);
                    graph[(i-1)*M+j].add(i*M+j);
                }
                if(map[i][j]=='D') {
                    graph[i*M+j].add((i+1)*M+j);
                    graph[(i+1)*M+j].add(i*M+j);
                }
                if(map[i][j]=='L') {
                    graph[i*M+j].add(i*M+j-1);
                    graph[i*M+j-1].add(i*M+j);
                }
                if(map[i][j]=='R') {
                    graph[i*M+j].add(i*M+j+1);
                    graph[i*M+j+1].add(i*M+j);
                }
            }
        }
        int result = 0;
        for(int i=0;i<N*M;i++){
            if(visit[i]) continue;
            result++;
            dfs(i);
        }

        System.out.println(result);
    }
    private static void dfs(int start){
        Stack<Integer> stack = new Stack<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int current = stack.pop();
            if(!visit[current]){
                visit[current]=true;
                for(int next:graph[current]){
                    stack.push(next);
                }
            }
        }
    }

}
