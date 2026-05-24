package ArraysBinarySearch;//use to find the max sum of the  subarray
import java.util.Scanner;

public class Kadane_algo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new  int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
//      solution 2 for the  problem
        System.out.println(  solve(arr, 0, 0));


        int currentsum= arr[0];
        int maxsum = arr[0];
        for(int i=1;i<n ;i++){
            currentsum = Math.max(arr[i],currentsum+arr[i]);
            maxsum = Math.max(maxsum , currentsum);
        }
        System.out.println(maxsum);
    }
    static int max = Integer.MIN_VALUE;
    static int ansStart = 0;
    static int ansEnd = 0;
    static int start = 0;

    public static int solve(int arr[] , int i, int sum ){
        if(i==arr.length){
           return max;
        }

        if(sum==0) start =i;
        sum +=arr[i];
        if(sum >max){
            max =sum;
            ansStart = start;
            ansEnd =i;
        }
        if(sum<0){
            sum= 0;
        }

        return solve(arr,i+1 ,sum);
    }

}
