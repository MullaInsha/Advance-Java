package revise;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

@Entity
public class Car {

private String name;
@Id
private int id;
private double price;

@OneToMany(mappedBy="car")

private List<Engine> engine; 



public List<Engine> getEngine() {
	return engine;
}

public void setEngine(List<Engine> engine) {
	this.engine = engine;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}


}
