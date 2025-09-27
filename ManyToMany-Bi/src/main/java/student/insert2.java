package student;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("ManyToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();	
	
	Subject s1=new Subject();
	s1.setSid(11);
	s1.setName("A");
	s1.setDays(40);
	
	Student sn1=new Student();
	sn1.setId(111);
	sn1.setName("huzaifa");
	sn1.setEmail("huz@gmail.com");
	
	
	Student sn2=new Student();
	sn2.setId(112);
	sn2.setName("Samiha");
	sn2.setEmail("sam@gmail.com");
	
	List<Student> list=Arrays.asList(sn1,sn2);
	s1.setStudent(list);	

	et.begin();
	em.persist(s1);
	em.persist(sn1);
    em.persist(sn2);
	et.commit();	
}
}
