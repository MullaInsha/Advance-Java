package homme;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
String name;
double price;
public String getName() {
	return name;
}
@Value(value="physics")
public void setName(String name) {
	this.name = name;
}
public double getPrice() {
	return price;
}
@Value(value="8765")
public void setPrice(double price) {
	this.price = price;
}
public void go() {
	System.out.println(name);
	System.out.println(price);
}
}
