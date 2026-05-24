package ArraysBinarySearch;

import java.util.Scanner;

public class Maximum_productSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new  int[n];

        for(int i=0 ; i<n ;i++){
            arr[i]= sc.nextInt();
        }
        optimalSolve(arr);
        int maxsum = arr[0];
        for(int i=0;i<n ;i++){
            int product=1;
            for(int j=i;j<n;j++){
                product *= arr[j];
                maxsum = Math.max(product,maxsum);
            }
        }
        System.out.println(maxsum);
    }
    public static void optimalSolve(int arr[]) {

        int prefix = 1;
        int suffix = 1;

        int ans = Integer.MIN_VALUE;

        int n = arr.length;

        for(int i = 0; i < n; i++) {

            // Reset when product becomes 0
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;

            // Left to Right product
            prefix *= arr[i];

            // Right to Left product
            suffix *= arr[n - i - 1];

            // Store maximum
            ans = Math.max(ans, Math.max(prefix, suffix));
        }

        System.out.println(ans);
    }
}
