package BacktrackingAndRecursion;
import java.util.*;
public class CombinationSum {
    static List<List<Integer>> ans = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++){
            arr[i] = sc.nextInt();
        }
        int t = sc.nextInt();

         funsol(0 , arr , t, new ArrayList<>());
        System.out.println(ans);
    }
    static void funsol(int index , int arr[] , int t , List<Integer> currect){

        if(t ==0){
            ans.add(new ArrayList<>(currect));
            return;
        }
        if(index == arr.length){
            return ;
        }
        if(arr[index]<=t){
            currect.add(arr[index]);
            funsol(index , arr,t-arr[index],currect);

//            backtrack
            currect.remove(currect.size()-1);
        }

//        skip current  element
        funsol(index+1, arr , t ,currect);
    }
}
