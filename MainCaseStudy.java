
class Vehicle {
    void start(String keyType) {
        System.out.println("Vehicle starts with " + keyType);
    }

    void fuel() {
        System.out.println("Vehicle uses fuel.");
    }
}

class Car extends Vehicle {

    @Override
    void fuel() {
        System.out.println("Car uses Petrol / Diesel.");
    }

    void start() {
        System.out.println("Car starts with Button.");
    }

    void carFeature() {
        System.out.println("Car has AC and Music System.");
    }
}

class Bike extends Vehicle {

    @Override
    void fuel() {
        System.out.println("Bike uses Petrol.");
    }

    void start() {
        System.out.println("Bike starts with Kick.");
    }

    void bikeFeature() {
        System.out.println("Bike has disc brakes.");
    }
}

public class MainCaseStudy {
    public static void main(String[] args) {

        System.out.println("---- Upcasting ----");
        Vehicle v1 = new Car();     
        Vehicle v2 = new Bike();    

        v1.fuel(); 
        v2.fuel();  

        System.out.println("\n---- Downcasting ----");
        Car c = (Car) v1;      
        c.carFeature();           

        Bike b = (Bike) v2;        
        b.bikeFeature();          

        System.out.println("\n---- Overloading ----");
        c.start();                     
        c.start("Key");            

        System.out.println("\n---- Calling Parent Methods ----");
        v1.start("Smart Key");         
        v2.start("Normal Key");        
    }
}
