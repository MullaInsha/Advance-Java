package ReviewProduct;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Review-Product");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	et.begin();
	Review r=new Review();
	r.setId(4);
	r.setReview("good");
	
	Review r1=new Review();
	r1.setId(5);
	r1.setReview("excellent");
	
	Product p=new Product();
	p.setId(103);
	p.setName("Iphone");
	p.setPrice("100000");
	
	r.setProduct(p);
	r1.setProduct(p);
	
	Product p2=new Product();
	p2.setId(102);
	p2.setName("Mobile");
	p2.setPrice("100000");
	
	
	Review re=new Review();
	re.setId(3);
	re.setReview("good-bad");
	re.setProduct(p2);	
	
	em.persist(r);
	em.persist(r1);
	em.persist(re);
	em.persist(p);
	em.persist(p2);
	et.commit();
	
	

	
}

}
