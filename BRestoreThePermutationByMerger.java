import java.util.*;

public class BRestoreThePermutationByMerger {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-->0){
            int a = sc.nextInt();
            int[] arr = new int[2*a];
            ArrayList<Integer> list = new ArrayList<>();

            for(int i=0; i<2*a; i++){
                arr[i]=sc.nextInt();
                if(!list.contains(arr[i]))list.add(arr[i]);
            }
            for(int i : list){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}