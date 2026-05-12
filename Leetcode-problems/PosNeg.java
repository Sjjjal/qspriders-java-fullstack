import java.util.*;
class positiveNagativeSign {
    public static void main(String[]args){
        int[] arr = {2, -3, 5, -1, -7, 4, 8, -2};
        System.out.println("Original_Array : " +Arrays.toString(arr));

     List<Integer> positive = new ArrayList<>();
     List<Integer> negative = new ArrayList<>();
    

    //  logic
    for(int num : arr){
        if(num>0){
            positive.add(num);
        }
        else{
            negative.add(num);
        }
    }
        System.out.println("Positive  :  "  + positive);
        System.out.println("Negative  : " + negative);
    }
}