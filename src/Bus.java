public class Bus extends Vehicle {
    private int passengerCapacity ;

    public Bus(String model,int year,double basePrice, int passsengerCapacity){
        super(model, year, basePrice) ;
        this.passengerCapacity = passsengerCapacity ;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(java.time.Year.now().getValue());
        return basePrice * 0.08 + passengerCapacity * 2 + age * 30;
    }

    @Override
    public void performService() {
        System.out.println("Performing bus service for " + model);
    }

    @Override
    public int getServiceIntervalKm() {
        return 20000;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Capacity=" + passengerCapacity;
    }

}
