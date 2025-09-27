package student;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("ManyToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	Subject s=em.find(Subject.class,3);
	if(s!=null) {
		List<Student> l=s.getStudent();
		for (Student st : l) {
			System.out.println(st.getName());
			System.out.println("show");
		}
		
	}
}
}
