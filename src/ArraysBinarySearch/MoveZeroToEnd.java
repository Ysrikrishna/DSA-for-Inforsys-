package ArraysBinarySearch;

import java.util.Scanner;
import java.util.Arrays;
public class MoveZeroToEnd {
    public static void main(String[] args){
        Scanner sc= new  Scanner(System.in);

        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0 ;i<n ;i ++){
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(MoveZero(arr)));
    }

    public static int[] MoveZero ( int [] arr){
        int j=-1;

        for(int i=0 ;i< arr.length;i++){
            if(arr[i]==0){
                j=i;
                break;
            }

        }
        if(j == -1) return arr ;

        for(int i=j+1 ;i< arr.length;i++){
            if(arr[i] !=0){
                int temp = arr[i];
                arr[i]= arr[j];
                arr[j]= temp;
                j++;
            }
        }
        return arr;
    }
}
