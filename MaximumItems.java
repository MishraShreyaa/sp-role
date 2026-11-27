import java.util.*;

public class MaximumItems {
    public static int solve(int n, int cost[] , int B){
        Arrays.sort(cost);
        int count=0;
        for(int i=0; i<n;i++){
            if(B>=cost[i]){
                B= B-cost[i];
                count++;
            }
            else{
                break;
            }

            

        }
return count;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int [] cost= new int[n];
        int B= sc.nextInt();
        for(int i=0; i<n; i++){
            cost[i]=sc.nextInt();
        }
        int result= solve(n, cost, B);
        System.out.println(result);
        sc.close();

    }
}
