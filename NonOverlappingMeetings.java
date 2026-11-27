import java.util.*;
public class NonOverlappingMeetings {
    public static int solve(int N, int[] start, int[] end){
       int count=0;
       int[][] m= new int[N][2];
       for(int i=0;i<N; i++){
        m[i][0]=start[i];
        m[i][1]=end[i];
       }
       Arrays.sort(m,(a,b)-> Integer.compare(a[1], b[1]));
       int lastEnd=m[0][1];
       for(int i=0; i<N; i++){
        if(m[i][0]>=lastEnd){
            count++;
            lastEnd=m[i][1];
        }
       }
        return count;
    }
    
public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int  N= sc.nextInt();
        int [] start= new int[N];
        int [] end= new int[N];
        
        for(int i=0; i<N; i++){
            start[i]=sc.nextInt();
            end[i]=sc.nextInt();
        }
         int result= solve(N,start,end);
        System.out.println(result);
        sc.close();

    }
}
