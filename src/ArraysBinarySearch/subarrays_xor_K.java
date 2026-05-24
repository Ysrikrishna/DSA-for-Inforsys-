package ArraysBinarySearch;

import java.util.HashMap;
import java.util.Scanner;

public class subarrays_xor_K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n= sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int k= sc.nextInt();
        int  currentXro= 0;
        int  ansXro = 0;
        int count=0;
        HashMap<Integer,Integer> hs = new HashMap<>();
        hs.put(0,1);
        for(int i=0; i<n;i++){
            currentXro = currentXro^arr[i];
            ansXro = currentXro^k;
            if(hs.containsKey(ansXro)){
                count += hs.get(ansXro);
            }
            hs.put(currentXro,hs.getOrDefault(currentXro,0)+1);
        }
        System.out.println(count);
    }
}
