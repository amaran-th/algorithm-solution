package boj.gold.boj16562;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

/**
 * @see <a href="https://www.acmicpc.net/problem/16562">link</a>
 */
public class Main {
    private static int N;
    private static int[] friendFee;
    private static boolean[][] friend;
    private static boolean[] visit;
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        friendFee = new int[N];
        friend = new boolean[N][N];
        visit = new boolean[N];
        st=new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            friendFee[i]=Integer.parseInt(st.nextToken());
        }

        for(int i=0;i<M;i++){
            st=new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken())-1;
            int b = Integer.parseInt(st.nextToken())-1;
            if(a==b) continue;
            friend[a][b]=true;
            friend[b][a]=true;
        }
        int result = 0;
        for(int i=0;i<N;i++){
            if(visit[i]) continue;
            result += dfs(i);
        }
        if(K<result) System.out.println("Oh no");
        else System.out.println(result);
    }
    private static int dfs(int start){
        // 한 친구 집단과 친구가 되기 위한 최소 비용
        int minFee = friendFee[start];
        Stack<Integer> stack = new Stack<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int current = stack.pop();
            for(int i=0;i<N;i++){
                if(friend[current][i]){
                    if(visit[i]) continue;
                    stack.push(i);
                    visit[i]=true;
                    minFee= Math.min(minFee, friendFee[i]);
                }
            }
        }
        return minFee;
    }

}
