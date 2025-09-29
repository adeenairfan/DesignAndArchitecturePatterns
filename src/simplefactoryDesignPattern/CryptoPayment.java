package simplefactoryDesignPattern;

public class CryptoPayment implements Payment {

@Override
public void process(double amount) {
System.out.println("Processing crypto payment: $" + amount);
}
}
