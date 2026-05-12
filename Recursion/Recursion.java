class Recursion{
    public static void main(String[]args){
        NaturalNumber(10);
    }
    public static void NaturalNumber(int n){
        // Base case :
        if(n==1){
            System.out.println(n);
        }
        // Recursion case
        else{
            System.out.println(n);
            NaturalNumber(n-1);
        }
    }
}