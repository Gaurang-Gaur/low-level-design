package solid.DependencyInversion;

 class WithoutDI {
//     Problem:
// - VehicleService directly depends on concrete class Car.
// - Replacing Car with Bike requires modifying VehicleService. voilation of openclose principle (ocp)
// - High coupling.
// Payment p=new UpiPayment(); NOTE : payments is not accessable here as interface default is package.public it's different package.
}
// class VechicleService{
//     private car=new Car();

//     public drive(){
//         car.start();
//     }
// }
