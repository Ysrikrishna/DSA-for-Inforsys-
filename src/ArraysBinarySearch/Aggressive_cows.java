package ArraysBinarySearch;

import java.util.Arrays;
import java.util.Scanner;

public class Aggressive_cows {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);

        int cows= sc.nextInt();
        int left =0 , right = arr[n-1]-arr[0];
        while (left<right){
            int mid = (left+right)/2;
            if(fun(arr, mid ,cows)){
                left=mid+1;
            }else {
                right=mid-1;
            }
        }
        System.out.println(left);
    }
    public static boolean fun(int n[] , int mid , int cows){
        int last = n[0];
         int cowscount =1;
        for(int i=1 ;i<n.length;i++){
            if(n[i]-last >=mid){
                last = n[i];
                cowscount++;
            }
        }
        return cowscount >= cows;

    }
}
