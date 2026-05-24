package ArraysBinarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Sum3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
//        Storing the  ans the list<list<int>>
        List<List<Integer>> ans = new ArrayList<>();
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0 ;i<n ;i++){
            arr[i] =sc.nextInt();
        }

        Arrays.sort(arr);

//        solution for the  3sum
        for(int i=0; i<n ;i++){
//            remove the deplicate element in the first  elements
            if(i>0 && arr[i]==arr[i-1])
                continue;
            int left = i+1 , right = n-1;
            while(left< right){
                int sum = arr[i]+arr[left]+arr[right];
                if(sum == 0){
                    ans.add(Arrays.asList(arr[i],arr[left],arr[right]));
                    left++;
                    right--;
                    while(left<right && arr[right] ==arr[right-1] )
                        right--;
                    while (left < right && arr[left] == arr[left - 1])
                        left++;
                } else if (sum<0) {
                    left++;
                } else{
                    right--;
                }
            }
        }

        System.out.println(ans);
    }
}
