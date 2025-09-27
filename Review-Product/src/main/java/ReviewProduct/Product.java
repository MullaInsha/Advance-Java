package ReviewProduct;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Product {
@Id
private int id;
private String name;
private String price;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getPrice() {
	return price;
}
public void setPrice(String price) {
	this.price = price;
}

}
