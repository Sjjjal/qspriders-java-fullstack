import java.util.*;
class solution{
    public static int maxProfit(int[]a){
        int n=a.length;
        int maximum=0;
        int CostPrice = a[0];

        for(int i=1; i<n; i++){
            int Sellprice = a[i];
         CostPrice = Math.min(CostPrice, Sellprice);
            int profit = Sellprice - CostPrice;
            maximum=Math.max(profit,maximum);
        }
        return maximum;

    }

    public static void main(String[]args){
        int[]a={7,1,5,3,6,4};
       System.out.println(maxProfit(a));
    }
}