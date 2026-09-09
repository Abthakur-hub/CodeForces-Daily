import java.util.*;
public class ALetterHome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            int s = sc.nextInt();

            int[] x = new int[n];

            for(int i=0; i<n; i++) {
                x[i] = sc.nextInt();
            }

            int l = x[0];
            int r = x[n-1];

            int ans = (r-l) + Math.min(Math.abs(s-l), Math.abs(s-r));

            System.out.println(ans);
        }
    }
}
