package student;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("ManyToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	Subject s1=new Subject();
	s1.setSid(1);
	s1.setName("java");
	s1.setDays(40);
	
	Subject s2=new Subject();
	s2.setSid(2);
	s2.setName("sql");
	s2.setDays(30);
	
	Subject s3=new Subject();
	s3.setSid(3);
	s3.setName("Html");
	s3.setDays(20);
	
	Student sn1=new Student();
	sn1.setId(101);
	sn1.setName("huzaifa");
	sn1.setEmail("huz@gmail.com");
	
	
	Student sn2=new Student();
	sn2.setId(102);
	sn2.setName("Samiha");
	sn2.setEmail("sam@gmail.com");
	
	
	
	List<Subject> slist=Arrays.asList(s1,s2,s3);	
	sn2.setSubject(slist);
	
	
//	List<Student> sl=Arrays.asList(sn1);	
//	s3.setStudent(sl);
	et.begin();

//	em.persist(s1);
//	em.persist(s2);
	//em.persist(s3);
	em.merge(sn2);
//	em.persist(sn1);
//	em.persist(sn2);
	et.commit();
	
}
}
