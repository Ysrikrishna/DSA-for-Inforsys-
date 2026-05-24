package ArraysBinarySearch;

import java.util.Scanner;

public class median_of_2Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m= sc.nextInt();
        int arr[] =  new int[n] ;
        int arr1[] = new int[m];

        for(int i=0;i<n ;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<m;i++){
            arr1[i]=sc.nextInt();
        }
        int low = 0;
        int high = n ;
        while(low<=high){
            int cut1= (low+high)/2;
            int cut2 = (n +m +1)/2-cut1;

            int l1 = cut1 == 0 ? Integer.MIN_VALUE : arr[cut1-1];
            int l2 = cut2 ==0 ? Integer.MIN_VALUE: arr1[cut2-1];

            int r1 = cut1 ==n ? Integer.MAX_VALUE: arr[cut1 ];
            int r2 = cut2 ==m ? Integer.MAX_VALUE: arr1[cut2];
            if(l1<=r2 && l2<=r1){
                if((n+m)%2 == 0){
                    System.out.println((Math.max(l1,l2) + Math.min(r1,r2))/2.0);
                }else{
                    System.out.println(Math.max(l1,l2));
                }
                break;
            }
            else if(l1>r2){
                high=cut1-1;
            }
            else {
                low = cut1 +1;
            }
        }
    }
}
