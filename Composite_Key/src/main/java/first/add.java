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
	s.setName("insha");
	s.setPhone(99887766);
	
	StudentId stid=new StudentId();
	stid.setId(102);
	stid.setEmail("inasha@gamil");
	
	
	s.setSid(stid);
	
	et.begin();
	em.persist(s);
	et.commit();
	
	
	
}
}
