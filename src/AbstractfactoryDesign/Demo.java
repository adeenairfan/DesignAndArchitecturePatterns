package AbstractfactoryDesign;

public class Demo {
	public static void main(String[] args) {
		//Windows
		Application winApp = new Application(new WindowsFactory());
		winApp.renderUI();
		//mac
		Application macApp = new Application(new MacFactory());
		macApp.renderUI();
}
}
