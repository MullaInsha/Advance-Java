package ReviewProduct;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class find {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Review-Product");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Query q=em.createQuery("select r from Review r");
	List<Review> v=q.getResultList();
	for (Review review : v) {
		System.out.println(review.getId());
		System.out.println(review.getReview());
	}
	Review r=em.find(Review.class, 1);
	if(r!=null) {
		System.out.println(r.getId()+" "+r.getReview()+" ");
		Product p=r.getProduct();
		System.out.println(p.getId()+" "+p.getName()+" "+p.getPrice());
	}
	else {
		System.out.println("not found");
	}
}
}
