package singletonDesignPattern;

import java.io.Serializable;
public class SerializationSafeSingleton implements Serializable {
private static final long serialVersionUID = 1L;
private static SerializationSafeSingleton instance;
private SerializationSafeSingleton() {
System.out.println("SerializationSafeSingleton instance created");
}
public static synchronized SerializationSafeSingleton getInstance() {
if (instance == null) {
instance = new SerializationSafeSingleton();
}
return instance;
}

protected Object readResolve() {
return getInstance();
}
public void showMessage() {
System.out.println("Hello from SerializationSafeSingleton!");
}
public static void main(String[] args) {
	SerializationSafeSingleton singleton = SerializationSafeSingleton.instance;
	singleton.getInstance();
	
	SerializationSafeSingleton anotherSingleton = SerializationSafeSingleton.instance;
	anotherSingleton.showMessage();
	
	System.out.println("Same Instance? " + (singleton == anotherSingleton));
	
}

}