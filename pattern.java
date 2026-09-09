import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        int a = 436135;
        int[] arr = Array(a);
        reverse(arr);
        int max = Max(arr);

        while(max>0){
            for(int i=0; i<arr.length; i++){
                if(arr[i]>0){
                    System.out.print("*"+" ");
                    arr[i]--;
                }
                else System.out.print("  ");
            }
            System.out.println();
            max--;
        }
    }

    public static int[] Array(int a ){
        int count = 0;
        int b = a;

        while(b>0){
            b/=10;
            count++;
        }

        int[] arr = new int[count];
        int i = 0;

        while(a>0){
            arr[i]=a%10;
            a/=10;
            i++;
        }

        return arr;
    }

    public static void reverse(int[] arr) {
        int a = 0;
        int b = arr.length-1;

        while(a<b){
            int temp = arr[a];
            arr[a]=arr[b];
            arr[b]=temp;

            a++;
            b--;
        }
    }

    public static int Max(int[] arr){
        int max = 0;

        for(int i=0; i<arr.length; i++){
            if(max<arr[i])max = arr[i];
        }

        return max;
    }
}