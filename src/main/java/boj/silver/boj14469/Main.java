package boj.silver.boj14469;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

/**
 * @see <a href="https://www.acmicpc.net/problem/14469">link</a>
 */
public class Main {

    public static void main(String[] args) throws IOException {
        final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int N = Integer.parseInt(br.readLine());
        CowLabel[] cowLabels= new CowLabel[N];
        for(int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());
            int arrive = Integer.parseInt(st.nextToken());
            int check = Integer.parseInt(st.nextToken());
            cowLabels[i]= new CowLabel(arrive, check);
        }
        List<CowLabel> sortedCowlabel = Arrays.stream(cowLabels).sorted(Comparator.comparing(cowLabel -> cowLabel.arrive)).collect(Collectors.toList());
        int time = 0;
        for(CowLabel cowLabel : sortedCowlabel){
            if(time<cowLabel.arrive) time = cowLabel.arrive;
            time+=cowLabel.check;
        }
        System.out.println(time);
    }
}

class CowLabel{
    int arrive;
    int check;

    CowLabel(int arrive, int check){
        this.arrive = arrive;
        this.check = check;
    }
}