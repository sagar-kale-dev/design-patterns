The Gang of Four (GoF) Design Patterns refer to a set of 23 classic software design patterns, documented in the highly influential 1994 book Design Patterns: Elements of Reusable Object-Oriented Software.

Authored by Erich Gamma, Richard Helm, Ralph Johnson, and John Vlissides (collectively known as the ‘Gang of Four’)

# Creational Design Patterns

Creational design patterns provide solutions to instantiate an Object in the best possible way for specific situations.

## 1. Singleton Design Pattern

The **Singleton Design Pattern** ensures that a class has only one instance and provides a global point of access to it. This pattern is particularly useful in scenarios where a single shared resource, such as a configuration manager, logging service, or database connection, is needed across the application. By restricting instantiation and using a static method to control access, Singleton helps maintain consistent state and avoids unnecessary duplication of resources. This pattern is widely used in software design for managing shared data or services in a centralized way.

## 2. Factory Design Pattern

The factory design pattern is used when we have a superclass with multiple sub-classes and based on input, we need to return one of the sub-class. This pattern takes out the responsibility of the instantiation of a class from the client program to the factory class.

Super class in factory design pattern can be an interface, abstract class or a normal java class.

1. Computer
2. Concrete Computer
3. Factory
4. Concrete Factory

Finally, client class to execute everything.

## 3. Abstract Factory Design Pattern

Abstract factory pattern is almost similar to Factory Pattern except the fact that its more like factory of factories.

## 4. Builder Design Pattern

Builder pattern was introduced to solve some of the problems with Factory and Abstract Factory design patterns when the Object contains a lot of attributes. There are three major issues with Factory and Abstract Factory design patterns when the Object contains a lot of attributes.

1. Too Many arguments to pass from client program to the Factory class that can be error prone because most of the time, the type of arguments are same and from client side its hard to maintain the order of the argument.
2. Some of the parameters might be optional but in Factory pattern, we are forced to send all the parameters and optional parameters need to send as NULL.
3. If the object is heavy and its creation is complex, then all that complexity will be part of Factory classes that is confusing.

## 5. Prototype Design Pattern

Prototype design pattern is used when the Object creation is a costly affair and requires a lot of time and resources and you have a similar object already existing. Prototype pattern provides a mechanism to copy the original object to a new object and then modify it according to our needs.

# Structural Design Patterns

Structural design patterns provide different ways to create a Class structure.

## 1. Adapter Pattern

Allows objects with incompatible interfaces to work together. Imagine your e-commerce app expects to work with a PaymentProcessor interface, but a third-party library provides PayPalAPI with a different interface.

## 2. Composite Pattern

The Composite Pattern is a structural design pattern used to treat individual objects and compositions of objects uniformly.

In simpler terms, it allows you to represent a hierarchical tree structure (like folders & files, organization chart, menu items, etc.) and work with all elements the same way.

#### Real-World Analogy

Think of a folder (directory) on your computer: A folder can contain files or other folders. When you open a folder, you want to handle files and subfolders in the same way.

1. Base component (Shape): Defines the common methods for leaf and composites.
2. Leaf (Circle, Triangle, Rectangle): Leaf implements base component and these are the building block for the composite.
3. Composites (Drawing): A composite object contains group of leaf objects and we should provide some helper methods to add or delete leafs from the group. We can also provide a method to remove all the elements from the group. Notice that composite also implements component and behaves similar to leaf except that it can contain group of leaf elements.

## 2. Bridge Pattern

When we have interface hierarchies in both interfaces and implementations, then the bridge design pattern is used to decouple the interfaces from the implementation and to hide the implementation details from the client programs. 

The implementation of the bridge design pattern follows the notion of preferring composition over inheritance.

 1. On the abstraction side you have a hierarchy of interfaces or abstract classes (e.g., Shape, maybe sub-shapes like CircleShape, SquareShape etc.).
 2. On the implementation side you also have a hierarchy (e.g., Color interface, and then RedColor, BlueColor, maybe GradientColor etc).
 3. Without a bridge, if you tried to mix them by inheritance alone you might end up with many classes like RedCircle, BlueCircle, RedSquare, BlueSquare etc (class explosion).

With the Bridge pattern you can decouple abstraction from implementation.

## 3. Decorator Pattern

Decorator design pattern is used to modify the functionality of an object at runtime. At the same time other instances of the same class will not be affected by this, so individual object gets the modified behavior.