package first;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class  FetchFullTable {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("kashinath");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Query q=em.createQuery("select s from student s");
	List<student> st=q.getResultList();
	et.commit();
	for (student student : st) {
		System.out.println(student.getId());
		System.out.println(student.getEmail());
		System.out.println(student.getName());
		System.out.println("-------------");
	}
	
	}
}
