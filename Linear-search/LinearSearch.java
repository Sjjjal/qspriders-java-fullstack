import java.util.*;
class LinearSearch{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[]args){
        int[]a={1,5,2,3,4,8,6,7,14,9,11};
        System.out.print("Enter the Key Elemment : ");
        int keyElement = sc.nextInt();
        System.out.println(Arrays.toString(a));
        System.out.println(LinearSearchFun(a,keyElement));
    }
    public static boolean LinearSearchFun(int[]a,int keyElement){
        // logic
        for(int i=0; i<a.length;i++){
            if(a[i]==keyElement)
                return true;
        }
        return false;
    }
}