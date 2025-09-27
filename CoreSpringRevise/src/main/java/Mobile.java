
public class Mobile {
String name;
double price;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public void go() {
	System.out.println(name);
	System.out.println(price);
}
}
