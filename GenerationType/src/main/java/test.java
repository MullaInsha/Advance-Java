

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("generation");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	student s=new student();
	s.setName("insha");
	
	
	et.begin();
	em.persist(s);
	et.commit();
	
	
	
}
}

