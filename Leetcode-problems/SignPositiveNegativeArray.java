import java.util.*;

class SignPositiveNegativeArray {
    public static int[] rearrange(int[] a) {
        int n = a.length;
        int[] res = new int[n];
        int positive = 0;
        int negative = 1;

        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                res[positive] = a[i];
                positive = positive + 2;
            } else {
                res[negative] = a[i];
                negative = negative + 2;
            }
        }
        return res;
    }

    public static void main(String[]args) {
        int[] a = {3, 4, -1, -3, 6, -2};
        int[] result = rearrange(a);
        System.out.println(Arrays.toString(result));

    }
}