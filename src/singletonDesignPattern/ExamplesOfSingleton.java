package singletonDesignPattern;

public class ExamplesOfSingleton {
public static void main(String[] args) {
System.out.println("=== Singleton Pattern Demo ===");
//basic 
BasicSingleton basic1 = BasicSingleton.getInstance();
BasicSingleton basic2 = BasicSingleton.getInstance();
System.out.println("BasicSingleton same instance? " + (basic1 == basic2));
// ThreadSafe 
ThreadSafeSingleton threadSafe1 = ThreadSafeSingleton.getInstance();
ThreadSafeSingleton threadSafe2 = ThreadSafeSingleton.getInstance();
System.out.println("ThreadSafeSingleton same instance? " + (threadSafe1 ==
threadSafe2));

// Eager Initialization
EagerSingleton eager1 = EagerSingleton.getInstance();
EagerSingleton eager2 = EagerSingleton.getInstance();
System.out.println("EagerSingleton same instance? " + (eager1 == eager2));
// Enum 
EnumSingleton enum1 = EnumSingleton.INSTANCE;
EnumSingleton enum2 = EnumSingleton.INSTANCE;
System.out.println("EnumSingleton same instance? " + (enum1 == enum2));
}
}