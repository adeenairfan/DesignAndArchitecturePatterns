package singletonDesignPattern;

public class BasicSingleton {
	
private static BasicSingleton instance;

private BasicSingleton() {
System.out.println("BasicSingleton instance created");
}

public static BasicSingleton getInstance() {
if (instance == null) {
instance = new BasicSingleton();
}
return instance;
}
public void showMessage() {
System.out.println("Hello from BasicSingleton!");
}

public static void main(String[] args) {
BasicSingleton singleton = BasicSingleton.getInstance();
singleton.showMessage();

BasicSingleton anotherSingleton = BasicSingleton.getInstance();
anotherSingleton.showMessage();

System.out.println("Same instance? " + (singleton == anotherSingleton));
}
}
