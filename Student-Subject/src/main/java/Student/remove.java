package Student;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Student-Subject");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Student s=em.find(Student.class, 2);
	Student s1=em.find(Student.class, 1);
	if(s!=null) {
		s.setSubject(null);
		s1.setSubject(null);
		Subject f=em.find(Subject.class,102);
		em.remove(f);
		et.commit();
	}
	
}
}
