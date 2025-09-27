package ReviewProduct;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Review-Product");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Review r=em.find(Review.class, 1);
	if(r!=null) {
		em.remove(r);
		System.out.println("removed");
		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
