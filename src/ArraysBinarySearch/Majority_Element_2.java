package ArraysBinarySearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Majority_Element_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        List<Integer> ls = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            if (map.get(arr[i]) >= (n / 3) + 1) {
                ls.add(arr[i]);
            }
        }

        System.out.println(ls);
    }

    //    optimal  apprech
    public static void solve(int arr[]) {
        int n = arr.length;
        int el1 = Integer.MIN_VALUE, el2 = Integer.MIN_VALUE, count1 = 0, count2 = 0;
        for (int i = 0; i < n; i++) {
            if (count1 == 0 && arr[i]!=el2) {
                el1 = arr[i];
                count1 = 1;
            } else if (count2 == 0 && arr[i]!= el1) {
                el2 = arr[i];
                count2 = 1;
            } else if (el1 == arr[i]) {
                count1++;
            } else if (el2 == arr[i]) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }
    }

}
