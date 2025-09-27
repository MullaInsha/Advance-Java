package student;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("ManyToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Subject s=em.find(Subject.class, 3);
	if(s!=null) {
		List<Student> st=s.getStudent();			
		for (Student student : st) {
			List<Subject> l=student.getSubject();
			l.remove(s);
			}
		em.remove(s);
		et.commit();			
		}
		
		
	}
}

