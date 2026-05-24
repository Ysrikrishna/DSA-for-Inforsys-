package ArraysBinarySearch;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeSet;

public class FrequencyBalancedWindow {
    public static void main(String[] args){
        Scanner  sc = new Scanner(System.in);

        int N = sc.nextInt();
        int C = sc.nextInt();

        int[] A = new int[N];
        int[] W = new int[N];

        for(int i=0 ; i< N ;i++){
            A[i] = sc.nextInt();
            W[i] = sc.nextInt();
        }

        long ans = maximumBalancedWeight(A, W, C);
        System.out.print(ans);
    }

    private static long maximumBalancedWeight(int[] A, int[] W, int C) {
        int N =A.length;

        long ans = Long.MIN_VALUE;

//        try every  category as majority
        for(int cat=0 ; cat<C ; cat++){
            int perf[] = new  int[N+1];
            int perfweight[] = new  int[N+1];

            for(int i=1; i<=N;i++){
                if(A[i-1] == cat){
                    perf[i] = perf[i-1]+1;
                }else{
                    perf[i] = perf[i-1]-1;
                }

                perfweight[i] = perfweight[i-1]+ W[i-1];
            }

            //Coordinate Compression of Prefix sums
            TreeSet<Integer> set = new TreeSet<>();

            for(int x: perf)
                set.add(x);
            HashMap<Integer,Integer> compress = new HashMap<>();
            int idx =0;

            for(int x:set)
                compress.put(x , idx++);

            int size =idx;
            long[] minWeight = new  long[size];
            Arrays.fill(minWeight,Long.MAX_VALUE);

//          process prefixes
            for(int i =0 ;i<=N ;i++){
                int current = compress.get(perf[i]);

//              Find minimum weight  among smaller  perfix sums
                long best = Long.MAX_VALUE;

                for(int j=0 ; j< current ; j++){
                    best = Math.min(best, minWeight[j]);
                }
                if(best != Long.MAX_VALUE){
                    ans = Math.max(ans, perfweight[i] - best);
                }

//                update current prefix
                minWeight[current] = Math.min(minWeight[current],perfweight[i]);
            }

        }
        return ans;
    }


}
