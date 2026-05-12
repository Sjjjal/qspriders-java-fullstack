class FindMissingNum{
    public static int FindMissingNummber(int[]a){
        int n=a.length;
        int sum = n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum=sum-a[i];
        }
        return sum;
    }
    public static void main(String[]args){
        int a[]={0,1,3,4,6,5};
        System.out.println(FindMissingNummber(a));
    }
}