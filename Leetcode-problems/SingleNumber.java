import java.util.*;
class SingleNumber{
    public static void main(String[]args){
        int[]a = {1,2,3,1,2,4,3};
        System.out.println(SingleNum(a));
    }

    public static int SingleNum(int[]a){
        int ans=0;
        int n=a.length;
        for(int i=0; i<n; i++){
             ans = ans ^ a[i]; 
        }
        return ans;
    }
}