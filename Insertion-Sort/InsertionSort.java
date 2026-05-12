import java.util.*;
class InsertionSort{
    public static void main(String[]args){
        int[]a={1,4,5,6,2};
        int n=a.length;
        for(int i=1; i<n;i++){
            int cur = a[i];
            int prev = i-1;

            while(prev>=0 && a[prev]>cur){
                a[prev+1]=a[prev];
                prev--;
            }
            a[prev+1]=cur;

        }
        System.out.println(Arrays.toString(a));
    }
}