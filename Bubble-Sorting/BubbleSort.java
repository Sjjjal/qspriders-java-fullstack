    import java.util.*;
    class BubbleSort {
        public static void main(String[] args) {
            int[] a = {5, 3, 8, 2, 1};
            int n = a.length;
            System.out.println("Before Sorting: " + Arrays.toString(a));
           for(int i=0; i<n-1;i++){
            for(int j=0; j<n-1;j++){
                // swap Logic
                if(a[j]>a[j+1]){
                    int temp =a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
           }
           System.out.println(Arrays.toString(a));

        }
        }