package Student;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Student-Subject");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Student stu =new Student();
	stu.setId(2);
	stu.setName("aab");
	stu.setEmail("aab");
	
	Subject sub =new Subject();
	sub.setSid(103);
	sub.setName("Html");
	sub.setDays(40);	
	
	
	et.begin();
	Subject s=em.find(Subject.class, 101);
	Subject s2=em.find(Subject.class, 102);
	List<Subject> l=Arrays.asList(s,s2,sub);
	stu.setSubject(l);
	em.persist(stu);
	em.persist(sub);

	et.commit();
}
}
