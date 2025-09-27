package Student;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Student-Subject");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Student stu =new Student();
	stu.setId(1);
	stu.setName("aa");
	stu.setEmail("aa");
	
	Subject sub =new Subject();
	sub.setSid(101);
	sub.setName("java");
	sub.setDays(60);
	
	Subject sub1 =new Subject();
	sub1.setSid(102);
	sub1.setName("sql");
	sub1.setDays(40);
	
	List<Subject> subj=Arrays.asList(sub,sub1);
	
	stu.setSubject(subj);
	
	et.begin();
	em.persist(stu);
	em.persist(sub);
	em.persist(sub1);
	et.commit();
}
}
