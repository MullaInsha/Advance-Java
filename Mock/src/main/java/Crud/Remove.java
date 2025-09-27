package Crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Mock");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Product s=em.find(Product.class,102);
	if(s!=null) {
		List<Customer> customer = s.getCustomer();
		
		for (Customer product2 : customer) {

			if(product2.getCid()==2)	
				
			{   customer.remove(product2);
			    em.merge(s);
			    em.remove(product2);
			    et.commit();
			    System.out.println("entered");
			}			
				
			
		
			
		}
		System.out.println("Removed");
		
	}
	
}
}
