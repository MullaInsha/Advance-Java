package Crud;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Product {
@Id
private int id;
private String name;
private Double price;

@JoinTable(joinColumns = @JoinColumn(name="pro_id"),inverseJoinColumns = @JoinColumn(name="cus_id"))
@ManyToMany(fetch=FetchType.EAGER)
private List<Customer> customer;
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

public Double getPrice() {
	return price;
}

public void setPrice(Double price) {
	this.price = price;
}

public List<Customer> getCustomer() {
	return customer;
}

public void setCustomer(List<Customer> customer) {
	this.customer = customer;
}

}
