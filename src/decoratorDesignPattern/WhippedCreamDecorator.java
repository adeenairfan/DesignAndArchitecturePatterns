package decoratorDesignPattern;

public class WhippedCreamDecorator extends CoffeeDecorator {
	public WhippedCreamDecorator(Coffee coffee) {
		super(coffee);
		}
		@Override
		public String getDescription() {
		return decoratedCoffee.getDescription() + ", Whipped Cream";
		}
		@Override

		public double getCost() {
			return decoratedCoffee.getCost() + 0.7;
}
		public static void main(String[] args) {
			Coffee coffee = new WhippedCreamDecorator(
					new SugarDecorator(
					new MilkDecorator(
					new SimpleCoffee())));

					System.out.println(coffee.getDescription() + " $" + coffee.getCost());
					
		}
}
