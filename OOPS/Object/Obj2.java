class BikeObjGen{
    public static void main(String args[]){
        Bike b1 = new Bike();
        Bike b2 = new Bike();


        // manual intilizition technique;
        b1.name = "pulsar";
        b1.color = "black";
        b1.price = 120000;
        

        b2.name = "MT";
        b2.color =  "Black";
        b2.price = 130000 ;

        b1.details();
        System.out.println("-----------------");
        b2.details();
        
    }
}