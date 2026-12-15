package FactoryMethodWithDI;

class FactoryMethodWithDI {
    //Apply Dependency inversion meaning simply depends on abstraction or interface 
    // higher module-->interface <--- lower module 

    public static void main(String args[]){
        // we can inject different implementations
        // No modification is vehicle service class
        // What are the actual benefits of DI?
        //1. Flexibility: Swap implementations without changing the dependent class.
        //2. Loose coupling: The class doesn't know how dependencies are created.
        //3. Testability: Inject mock implementations during unit testing.
        //4. Maintainability: Changes to concrete implementations are less likely to affect the service.
        // VehicleService v= new VehicleService(new Car()); //  here dependency is car
        //  VehicleService b= new VehicleService(new Bus());// here dependency is bus
        // v.drive();
        // b.drive();

        Vehicle vehicle = VehicleFactory.createVehicle("car");

        VehicleService service = new VehicleService(vehicle);

        service.drive();
    }

}

interface Vehicle{
    public void start();
}

// lower module
class Car implements Vehicle{
    @Override
    public void start(){
        System.out.println("car started");
    }
}

class Bus implements Vehicle{
    @Override
    public void start(){
        System.out.println("Bus started");
    }
}

// higher module =VehicleService.
// No implementation of interface but it's still dependency as it using the 
// variable of type Vehicle
// Absolutely YES.

// VehicleService depends on Vehicle because:
// - It declares a variable of type Vehicle.
// - Its constructor accepts a Vehicle.
// - Its drive() method calls vehicle.start().
// Dependency does not mean implementing an interface. 
// Using a type in your class is also a dependency.

        

class VehicleService {

    public Vehicle vehicle;
    // "Dependency Injection is a design technique in which a class receives its required dependencies from outside rather than creating them itself. 
    // This reduces tight coupling and makes the code more flexible, reusable, and testable."
    // inshort : "DI means a class doesn't create its own dependencies; it receives them from outside."
    public VehicleService(Vehicle v){ // this is dependency injection 
        vehicle=v;
    }
    public void drive(){
        vehicle.start();
    }
}

class VehicleFactory{
    public static Vehicle createVehicle(String type) {

        if (type.equals("car")) {
            return new Car();
        }

        if (type.equals("bus")) {
            return new Bus();
        }

        throw new IllegalArgumentException("Invalid vehicle");
    }
}
// Concept	                Responsibility
// DIP  	                High-level modules depend on abstractions
// Factory	                Encapsulates object creation
// Dependency Injection	    Supplies dependencies from outside
// Factory + DIP	        Factory creates concrete objects but returns abstractions

// NOTE: Still is voilates the open close principle 
