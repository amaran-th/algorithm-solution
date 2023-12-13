package boj.silver.boj1966;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

/**
 * @see <a href="https://www.acmicpc.net/problem/1966">link</a>
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for(int i=0;i<T;i++){
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            Queue<Document> documents = new ArrayDeque<>();
            st = new StringTokenizer(br.readLine());
            Document target=null;
            for(int j=0;j<N;j++){
                Document document = new Document(Integer.parseInt(st.nextToken()),j);
                if(j==M) target = document;
                documents.add(document);
            }
            int result = 0;
            while(true){
                Document current = documents.poll();
                int max = documents.stream()
                        .map(Document::getPriority)
                        .max(Integer::compareTo).orElse(-1);
                if(max>current.getPriority()) documents.add(current);
                else {
                    result++;
                    if(current.equals(target)){
                        System.out.println(result);
                        break;
                    }
                }
            }
        }
    }

}

class Document{
    int priority;
    int index;
    public Document(int priority, int index){
        this.priority=priority;
        this.index=index;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Document document = (Document) o;
        return priority == document.priority && index == document.index;
    }

    @Override
    public int hashCode() {
        return Objects.hash(priority, index);
    }
}
