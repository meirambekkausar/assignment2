public class Bus extends Vehicle {

    private int passengerCapacity;
    public Bus(String model, int year, double basePrice, int passengerCapacity){
        super(model , year , basePrice);
        this.passengerCapacity = passengerCapacity;

        @Override
        public double calculateInsuranceFee() {

            int age=getAge(2025) ;
            return basePrice * 0.08 + passengerCapacity*50 ;
        }

    }

}
