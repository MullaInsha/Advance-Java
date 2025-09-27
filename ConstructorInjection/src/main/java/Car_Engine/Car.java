package Car_Engine;

public class Car {
String brand;
Engine engine;
public Car(String brand, Engine engine) {

	this.brand = brand;
	this.engine = engine;
}
public void car() {
	System.out.println(brand);
	engine.display();
}

}
