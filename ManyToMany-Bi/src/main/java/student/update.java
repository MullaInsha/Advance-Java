package student;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("ManyToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	Subject s=em.find(Subject.class,1);
	Student a=new Student();
	a.setId(105);
	a.setName("madiha");
	a.setEmail("madi@123");
	
	List<Student> l=s.getStudent();
	l.add(a);
	em.persist(a);
	List<Subject> sub=Arrays.asList(s);
	a.setSubject(sub);
//	for (Subject subject : sub) {
//		System.out.println(subject.getName());
//	}
	et.commit();
	}
}
