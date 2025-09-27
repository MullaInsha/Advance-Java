package Crud;


import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Merge {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Mock");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	Customer s=em.find(Customer.class,1);
	if(s!=null) {
		List<Product> product = s.getProduct();
		for (Product product2 : product) {
			product2.setPrice(54.55);
			em.merge(s);
			et.commit();
		}
		System.out.println("updated");
		
	}
	
}
}
