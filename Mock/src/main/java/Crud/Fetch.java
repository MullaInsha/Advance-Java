package Crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Mock");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Product p=em.find(Product.class,101);
	if(p!=null) {
		
		System.out.println("--------Product------");
		System.out.println(p.getId());
		System.out.println(p.getName());
		System.out.println(p.getPrice());
		
		List<Customer> customer = p.getCustomer();
		for (Customer c : customer) {
			System.out.println("----Customer-----");
			System.out.println(c.getCid());
			System.out.println(c.getName());
		}
		
	}
	
}
}
