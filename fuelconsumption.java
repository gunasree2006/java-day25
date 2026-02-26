class fuelconsumption{
    public static void main(String args[]){
        double litres=20;
        double distance=150;
        double european=(distance*0.6214)/(litres*0.2642); //1 litre=0.2642 gallons and 1 km =0.6214 miles
        double one_km_fuel=(litres/distance);
       double hundred_km_fuel=(one_km_fuel)*100.0;
    System.out.printf("litres/100km: %.2f",hundred_km_fuel);
    System.out.println();
    System.out.printf("gallons/milles: %.2f",european);
    }
}