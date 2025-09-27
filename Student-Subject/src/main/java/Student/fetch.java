package Student;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Student-Subject");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
//	
//	Student s=em.find(Student.class, 1);
//	if(s!=null) {
//		System.out.println("details");
//		System.out.println(s.getId());
//		System.out.println(s.getName());
//		System.out.println(s.getEmail());
//		List<Subject> l=s.getSubject();
//		for (Subject subject : l) {
//			System.out.println(subject.getSid());
//			System.out.println(subject.getName());
//			System.out.println(subject.getDays());
//		}
//	}
	

	Subject s=em.find(Subject.class, 1);
	if(s!=null) {
		System.out.println("Subject");
		System.out.println(s.getSid());
		System.out.println(s.getName());
		System.out.println(s.getDays());
		
	
	}
}
}
