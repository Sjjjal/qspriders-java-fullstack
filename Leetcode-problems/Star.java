class Star {
    static int n = 5;
    public static void main(String[] args) {
        

    // Pyramid Star Printing :
    System.out.println("\n Pyramid Star Printing:");
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i;j++){
            System.out.print(" ");
        }

        for(int j=1; j<=i;j++){
            System.out.print("* ");
        }
        System.out.println();
    }
     System.out.println("\nReverse Star Printing:");
    Reverse();
     System.out.println("\nOrder Star Printing:");
     Noraml();
     System.out.println("\nInverted Triangle Star Printing:");
     InvertedTriangle();
     System.out.println("\nInverted Triangle Star Printing:");
     HollowSquare();
    


    }


    //reverse the Star:
    public static void Reverse(){
        for(int i=5;i>=0 ; i--){
            for(int j=0; j<i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    // Normal Star:
    public static void Noraml(){
        for(int i=1; i<=n;i++){
            for(int j=1; j<i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Inverted-Triangle Star Printing :
    public static void InvertedTriangle(){
        int k=1;
        for(int i=n; i>=k; i--){

             for(int j=1; j<=n-i;j++){
            System.out.print(" ");
        }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    //  HollowSquare();
     public static void HollowSquare(){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n;j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
     }
     }
}





