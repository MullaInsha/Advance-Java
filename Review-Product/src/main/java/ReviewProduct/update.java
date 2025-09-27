package ReviewProduct;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Review-Product");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	Review r=new Review();
	r.setId(4);
	r.setReview("gg");
	em.merge(r);
	et.commit();

	
//	et.begin();
//	Review r=em.find(Review.class, 3);
//	if(r!=null) {
//		r.setReview("bad");
//		em.merge(r);
//		et.commit();
//	}
//	else {
//		System.out.println("not found");
//	}
}
}
