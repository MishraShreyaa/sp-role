import java.util.*;

public class MaxEvents {
   public static int solve(int N, int[][]events){
   if(N==0) return 0;
   Arrays.sort(events,(a,b) -> Integer.compare(a[1], b[1]));
   int count=1;
   int lastEnd=events[0][1];
   for(int i=1; i<N; i++){
    if(events[i][0]>=lastEnd){
        count++;
        lastEnd=events[i][1];
    }
   }
 return count;
   }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[][] events = new int[N][2];

        for (int i = 0; i < N; i++) {
            events[i][0] = sc.nextInt(); 
            events[i][1] = sc.nextInt(); 
        }

        System.out.println(solve(N, events));
        sc.close();
    }
}