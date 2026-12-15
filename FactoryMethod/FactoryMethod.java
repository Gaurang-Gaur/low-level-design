// we you factory Method when we need to make preprocess, work before creating a object.
// it use runtime polymorphism to work 

abstract  class Animal{
    abstract public String sound(){
        return "Animal Sound"
    };
}
  class Dog extends Animal{
     public String sound(){
    return "Woof";
    };
}

  class Cat extends Animal{
    public String sound(){
        return "Meow";
    }
}

abstract class AnimalCreator{

    abstract Animal creator();
    public void process(){
        Animal a=creator();
        System.out.println(a.sound());
    }
}

 class DogCreator extends AnimalCreator{
    public Animal creator(){
        return new Dog();
    }
}
 class CatCreator extends AnimalCreator{

    public Animal creator(){
        return new Cat();
    }
}

public class FactoryMethod{

    // ctrl+shift+v for better view of md file
        public static void main(String []args){
            AnimalCreator d=new CatCreator(); // here is follow liskov substituion principal
            //  as parent class can be replaced by subclass like Dogcreator or Catcretor
            // ex: AnimalCreator d=new AnimalCreator() ; replaced by two subclass but remember sibling class can't replace 
            // each other this doesn't comes under liskov substitution principle.

            d.process();
        }
}