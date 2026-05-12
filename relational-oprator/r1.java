class r1{
    public static void main (String[]args){
        int marks = 75;
        int passmarks = 35;

        boolean r1 = marks > passmarks;
        boolean r2 = marks < passmarks;
        boolean r3 = marks >=passmarks;
        boolean r4 = marks <=passmarks;
        boolean r5 = marks == passmarks;
        boolean r6 = marks != passmarks;

        System.out.println("Marks : " + marks);
        System.out.println("Passmarks : " + passmarks);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println(r4);
        System.out.println(r5);
        System.out.println(r6);

    }
}