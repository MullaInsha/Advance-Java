package Crud;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;



public class Insert {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Mock");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Product p=new Product();
	p.setId(102);
	p.setName("Soap");
	p.setPrice(50.2);
	
	Customer c1=new Customer();
	c1.setCid(11);
	c1.setName("Insha");
	
	
	Customer c2=new Customer();
	c2.setCid(2);
	c2.setName("Samiha");
	
	p.setCustomer(Arrays.asList(c1,c2));

	
	et.begin();
	em.persist(p);
	em.persist(c1);
	em.persist(c2);
	et.commit();
}
}
