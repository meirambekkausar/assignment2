public abstract class Vehicle implements Servicable{
    protected int id ;
    protected static int idGen;
    protected String model ;
    protected int year;
    protected double basePrice ;

    protected Vehicle(String model,int year,double basePrice){
        this.id = idGen++ ;
        setModel(model) ;
        setYear(year);
        setBasePrice(basePrice) ;
    }


    public int getId() {
        return id ;
    }
    public String getModel(){
        return model ;
    }
    public int getYear() {
        return year ;
    }
    public double getBasePrice(){
        return basePrice ;
    }

    //setters w validation
    public void setModel(String model){
        if(model==null || model.isBlank()){
            throw new IllegalArgumentException("model cannot be null or empty");
        }
        this.model = model ;

    }

    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue() ;
        if(year < 1980 || year < currentYear){
            throw new IllegalArgumentException("year is invalid");
        }
        this.year = year;
    }

    public static void setIdGen(int idGen) {
        Vehicle.idGen = idGen;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("price cannot be less than 0");
        }
        this.basePrice = basePrice;
    }

    public int getAge(int currentYear) {
        return currentYear - year ;
    }

    public abstract double calculateInsuranceFee() ;

    @Override
    public String toString() {
        return "id= " + id
                + " Model= " + model
                +" year= " + year
                + " Base price= " + basePrice ;
    }
}