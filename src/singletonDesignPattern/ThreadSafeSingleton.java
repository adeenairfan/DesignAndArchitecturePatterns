package singletonDesignPattern;

public class ThreadSafeSingleton {
	
private static ThreadSafeSingleton instance;
private ThreadSafeSingleton() {
System.out.println("ThreadSafeSingleton instance created");
}

public static synchronized ThreadSafeSingleton getInstance() {
if (instance == null) {
instance = new ThreadSafeSingleton();
}
return instance;
}
public void showMessage() {
System.out.println("Hello from ThreadSafeSingleton!");
}
public static void main(String[] args) {
	ThreadSafeSingleton threadSafe = ThreadSafeSingleton.getInstance();
	ThreadSafeSingleton anotherthreadSafe = ThreadSafeSingleton.getInstance();
	threadSafe.getInstance();
	anotherthreadSafe.showMessage();	
}
}