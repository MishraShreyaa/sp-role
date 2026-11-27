import java.util.*;

public class SaplingFit {
    public static int solve(int n, int m, int[]sap, int[] width){
        Arrays.sort(sap);
        Arrays.sort(width);
        int count=0;
        int i=0;
        int j=0;
        while(i<n && j<m){
            if(sap[i]<=width[j]){
              i++;
              j++;
              count++;
            }
            else{
                j++;
            }
        }
 return count;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int m= sc.nextInt();
        int [] sap= new int[n];
        int [] width= new int[m];
        
        for(int i=0; i<n; i++){
            sap[i]=sc.nextInt();
        }
        for(int i=0; i<m; i++){
            width[i]=sc.nextInt();
        }
        int result= solve(n,m,sap, width);
        System.out.println(result);
        sc.close();

    }
}

