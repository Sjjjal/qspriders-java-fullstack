import java.util.*;
class RemoveDupliArray{
    public static void main(String[]args){
        // int[]a ={10,20,30,10,10,60,70,20,20,30};
        int n = a.length;
    for(int i=0; i<n; i++){
    for(int j=i+1; j<n;j++){
        if(a[i]==a[j]){
            for(int k=j; k<n-1; k++){
                a[k]=a[k+1];
            }
            n--;
        }
    }
        
    }
    int []res = Arrays.copyOf(a,n);
    System.out.println(Arrays.toString(res));
    }
}