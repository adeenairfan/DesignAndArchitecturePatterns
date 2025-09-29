package methodFactoryDesign;

public class LogisticsApp {
	public static void main(String[] args) {
		Logistics logistics = new RoadLogistics();
		logistics.planDelivery(); 
		}
}
