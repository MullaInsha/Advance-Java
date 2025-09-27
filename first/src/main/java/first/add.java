package first;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class add {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("kashinath");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	student s=new student();
	s.setId(3);
	s.setEmail("insha@gmail.com");
	s.setName("insha");
	s.setPhone(99887766);
	
	et.begin();
	em.persist(s);
	et.commit();
	
	
	
}
}
