package ArraysBinarySearch;//Problem Statement: Given an integer array nums of size n containing values from [1, n] and each value appears exactly once in the array, except for A, which appears twice and B which is missing.
//Return the values A and B, as an array of size 2, where A appears in the 0-th index and B in the 1st index.

import java.util.HashMap;
import java.util.Scanner;

public class Find_Repeating_Missing_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n ;i++){
            arr[i]= sc.nextInt();
        }

        HashMap<Integer,Integer> hs = new HashMap<>();
        for(int i=0 ;i<n ;i++){
            hs.put(arr[i],hs.getOrDefault(arr[i],0)+1);
        }
        optimalsol(arr);
        int  rep =-1 , miss =-1;
//        find the repeating and  misiinf no
        for(int i =1 ;i<=n ;i++){
            if(hs.containsKey(i)){
                if(hs.get(i)==2){
                    rep=i;
                }
            }else{
                miss =i;
            }
        }
        System.out.println("Repeating no: "+rep+"  Missing no: "+miss);
    }
    public static void optimalsol(int arr[]){
        long n = arr.length;

        long sn= n*(n+1)/2;
        long S2n = n*(n+1)*(2*n+1)/6;
        long s=0,s2 =0;
        for(int i=0;i<n;i++){
            s +=arr[i];
            s2 +=(long)arr[i]*arr[i];
        }
        long val1 = s-sn;
        long val2 = s2-S2n;

        val2 = val2/val1;
        long x= (val2+val1)/2;
        long y= x-val1;
        System.out.println(x +","+y);
    }
}
