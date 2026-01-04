import javax.crypto.spec.PSource;

public class Car extends Vehicle {
    private int numberOfDoors ;

    public Car(String model,int year,double basePrice , int numberOfDoors){
        super(model, year , basePrice) ;
        this.numberOfDoors = numberOfDoors ;
    }

    public int getNumberOfDoors(){
        return numberOfDoors ;
    }

    @Override
    public double calculateInsuranceFee(){
        int age=getAge(java.time.Year.now().getValue());
        return basePrice * 0.05 + age*20 ;
    }

    @Override
    public void performService(){
        System.out.println("performing car service for " + model);
    }

    @Override
    public int getServiceIntervalKm(){
        return 15000 ;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Doors=" + numberOfDoors ;
    }

}
