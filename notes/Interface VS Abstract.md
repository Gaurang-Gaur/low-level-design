# Abstract Class vs Interface in Java

| Feature                       | Abstract Class                    | Interface                                             |
| ----------------------------- | --------------------------------- | ----------------------------------------------------- |
| Instantiate directly?         | No                                | No                                                    |
| Constructor allowed?          | Yes                               | No                                                    |
| Instance fields?              | Yes                               | No. Fields are implicitly `public static final`.      |
| Can have implemented methods? | Yes                               | Yes, using `default`, `static`, and `private` methods |
| Inheritance                   | A class can extend only one class | A class can implement multiple interfaces             |

## Remember

- **Abstract class:** Its constructor initializes the superclass portion of a concrete subclass object.
- **Interface:** It defines a contract that implementing classes must follow, so it cannot have a constructor.

## Example

```java
abstract class Animal {
    Animal() {
        System.out.println("Animal constructor");
    }

    abstract void sound();
}

interface Flyable {
    void fly();
}
```

**Key takeaway:** An abstract class can have a constructor even though you cannot instantiate it directly. An interface cannot have a constructor.
**Remember:** An abstract class constructor initializes the superclass portion of a concrete subclass object. An interface defines a contract, so it has no constructor.
give me md formate
