package simplefactoryDesignPattern;

public class PaymentFactory {
	public Payment createPayment(String type) {
		return switch (type.toLowerCase()) {
		case "creditcard" -> new CreditCardPayment();
		case "paypal" -> new PaypalPayment();
		case "crypto" -> new CryptoPayment();
		default -> throw new IllegalArgumentException("Unknown payment type");
		};
		}
}
