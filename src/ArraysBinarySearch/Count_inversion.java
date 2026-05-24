package ArraysBinarySearch;

import java.util.ArrayList;
import java.util.Scanner;

public class Count_inversion {
    static int count = 0;
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++){
            arr[i]=sc.nextInt();
        }

        int count =0;
        for(int i=0;i<n;i++){
           for(int j=i+1;j<n;j++){
               if(arr[i]>arr[j]){
                   count++;
               }
           }
        }
        System.out.println(count);

        mergeSort(arr,0, n-1);
        System.out.println(count);
    }
//    optimal solve
    public static void  mergeSort( int arr[] ,int low ,int hight){
        if(low >=hight) return;
        int mid = (low + hight)/2;
        mergeSort(arr,low , mid);
        mergeSort(arr , mid+1 , hight);
        mergeSort(arr , low , mid  ,hight);
    }

    public static void mergeSort(int arr[] ,int  low , int  mid,int hight){
        ArrayList<Integer> temp = new ArrayList<>();

        int left =low ;
        int right = mid+1;

        while (left <= mid && right <=hight){
            if(arr[left]<= arr[right]){
                temp.add(arr[left]);
                left++;
            }
            // right is smaller
            else{

                count += (mid - left + 1);
                temp.add(arr[right]);
                right++;
            }
        }
        while (left <= mid){
            temp.add(arr[left]);
            left++;
        }
        while(right<= hight){
            temp.add(arr[right]);
            right++;
        }
        for(int i = low ; i<=hight ;i++){
            arr[i] = temp.get(i-low);
        }
    }
}
