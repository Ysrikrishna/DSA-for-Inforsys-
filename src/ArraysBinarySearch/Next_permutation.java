package ArraysBinarySearch;

import java.util.*;

public class Next_permutation {

    static void reverse(int[] arr, int s, int e){

        while(s < e){

            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;

            s++;
            e--;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int index = -1;

        // Step 1: Find breakpoint
        for(int i = n - 2; i >= 0; i--){

            if(arr[i] < arr[i + 1]){
                index = i;
                break;
            }
        }

        // If no next permutation
        if(index == -1){

            reverse(arr, 0, n - 1);

            System.out.println(Arrays.toString(arr));
            return;
        }

        // Step 2: Find next greater element
        for(int i = n - 1; i > index; i--){

            if(arr[i] > arr[index]){

                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;

                break;
            }
        }

        // Step 3: Reverse right half
        reverse(arr, index + 1, n - 1);

        System.out.println(Arrays.toString(arr));
    }
}