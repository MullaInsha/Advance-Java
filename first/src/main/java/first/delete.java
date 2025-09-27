package first;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class delete {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("kashinath");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	student st=em.find(student.class, 3);
	
	if(st!=null) {
	em.remove(st);
	et.commit();
	System.out.println("deleted");
	
	}
	else {
		System.out.println("not found");
	}
}
}
