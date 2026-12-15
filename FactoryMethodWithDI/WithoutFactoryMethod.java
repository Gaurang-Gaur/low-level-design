package FactoryMethodWithDI;

 class WithoutFactoryMethod {
//     Problem:
// - VehicleService directly depends on concrete class Car.
// - Replacing Car with Bike requires modifying VehicleService. voilation of openclose principle (ocp)
// - High coupling.
}
// class VechicleService{
//     private car=new Car();

//     public drive(){
//         car.start();
//     }
// }
