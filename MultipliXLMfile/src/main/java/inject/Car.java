package inject;

public class Car {
private String name;
private String brand;
private Engine engine;

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getBrand() {
	return brand;
}

public void setBrand(String brand) {
	this.brand = brand;
}

public Engine getEngine() {
	return engine;
}

public void setEngine(Engine engine) {
	this.engine = engine;
}
public void detail() {
	System.out.println(name);
	System.out.println(brand);
	//System.out.println(engine.getCc());
	engine.dis();
}


}
