package builderDesignPattern;

public class BuilderPatternDemo {
public static void main(String[] args) {
User user1 = new User.UserBuilder("John", "Doe")
.age(30)
.phone("1234567")
.address("123 Main St")
.build();
System.out.println(user1);
User user2 = new User.UserBuilder("Jane", "Smith")
.age(25)
.build(); 
System.out.println(user2);

try {
User user3 = new User.UserBuilder("Bob", "Builder")
.age(-5)
.build();

} catch (IllegalStateException e) {

System.out.println("Error: " + e.getMessage());
}
}
}