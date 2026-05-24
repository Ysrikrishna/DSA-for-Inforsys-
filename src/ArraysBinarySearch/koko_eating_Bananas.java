package ArraysBinarySearch;

import java.util.Arrays;
import java.util.Scanner;

public class koko_eating_Bananas {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++){
            arr[i]=sc.nextInt();
        }
        int h = sc.nextInt();
        int max = Arrays.stream(arr).max().getAsInt();

        int low =0, high = max;
        while(low<high){
            int mid = (low+high)/2;
            if(fun(arr, mid,h)){
                   high=mid;
            }else {
                low = mid+1;
            }
        }
        System.out.println(low);
    }
    public static boolean fun(int arr[] ,int mid , int h){
        int total =0;
        for(int n: arr){
            total += (int)Math.ceil((double)n / mid);
        }

        return total <= h;
    }
}
