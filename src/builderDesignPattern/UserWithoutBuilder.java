package builderDesignPattern;

public class UserWithoutBuilder {
private String firstName; 
private String lastName;
private int age; 
private String phone; 
private String address; 
public UserWithoutBuilder(String firstName, String lastName) {
this(firstName, lastName, 0);
}
public UserWithoutBuilder(String firstName, String lastName, int age) {
this(firstName, lastName, age, "");
}

public UserWithoutBuilder(String firstName, String lastName, int age, String phone) {
this(firstName, lastName, age, phone, "");
}
public UserWithoutBuilder(String firstName, String lastName, int age, String phone, String
address) {
this.firstName = firstName;
this.lastName = lastName;
this.age = age;
this.phone = phone;
this.address = address;
}
public UserWithoutBuilder(UserWithoutBuilder userBuilder) {
}
}