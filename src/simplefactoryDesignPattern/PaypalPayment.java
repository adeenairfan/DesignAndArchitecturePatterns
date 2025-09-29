package simplefactoryDesignPattern;

public class PaypalPayment implements Payment {
	@Override
	public void process(double amount) {
	System.out.println("Processing PayPal payment: $" + amount);
	}
}
