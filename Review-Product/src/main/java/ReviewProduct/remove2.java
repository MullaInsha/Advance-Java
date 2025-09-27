package ReviewProduct;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Review-Product");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Product r = em.find(Product.class, 101);

	if (r != null) {
	    // Assuming you have a bi-directional relationship
	    // First, find and remove all reviews for the product
	    List<Review> reviews = em.createQuery("SELECT rev FROM Review rev WHERE rev.product = :product")
	                             .setParameter("product", r)
	                             .getResultList();

	    for (Review review : reviews) {
	        em.remove(review);
	    }

	    // Now remove the product
	    em.remove(r);
	    et.commit();
	    System.out.println("Product and its reviews removed");
	} else {
	    System.out.println("Product not found");
	}
//	et.begin();
//	Review a=em.find(Review.class, 4);
//	Review a1=em.find(Review.class, 5);
//	
//	Product r=em.find(Product.class, 103);
//	if(r!=null) {
//		em.remove(a);
//		em.remove(a1);
//		em.remove(r);
//		System.out.println("removed");
//		et.commit();
//	}
//	else {
//		System.out.println("not found");
//	}
	
}
}
