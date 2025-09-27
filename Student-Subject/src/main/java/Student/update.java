package Student;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("Student-Subject");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Student f=em.find(Student.class, 4);
		if(f==null) {
			 f=new Student();
			f.setId(4);
		}
		f.setEmail("m@");
		em.merge(f);
		et.commit();
		
	}

}

