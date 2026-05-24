package ArraysBinarySearch;

import java.util.Scanner;

public class Binary_sersch_rotated2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++){
            arr[i]=sc.nextInt();
        }
        int targat = sc.nextInt();

        int low =0;
        int high = n-1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]==targat) {
                System.out.println(mid);
                return;
            }
            if(arr[mid] == arr[low] && arr[mid]==arr[high]){
                low++;
                high--;
                continue;
            }
            if(arr[low]<=arr[mid]){
                 if(arr[low]<=targat && targat <arr[mid]){
                     high = mid-1;
                 }else {
                     low = mid+1;
                 }
            }else{
                if(arr[mid]<=targat && targat <=arr[high]){
                    low = mid+1;
                }else{
                    high =mid-1;
                }
            }


        }

    }
}
