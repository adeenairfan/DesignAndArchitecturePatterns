package singletonDesignPattern;

public class EagerSingleton {

	private static EagerSingleton instance = new EagerSingleton();
	private EagerSingleton() {
	System.out.println("EagerSingleton instance created");
	}
	public static EagerSingleton getInstance() {
	return instance;
	}
	public void showMessage() {
	System.out.println("Hello from EagerSingleton!");
	}
	public static void main(String[] args) {
		EagerSingleton singleton = EagerSingleton.instance;
		singleton.showMessage();
		EagerSingleton anotherSingleton = EagerSingleton.instance;
		anotherSingleton.showMessage();
		System.out.println("Sa"
				+ "me instance? " + (singleton == anotherSingleton));
	}
	
	}
