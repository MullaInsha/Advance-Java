package revise;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("revise");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car c=new Car();
	c.setId(1);
	c.setName("honda");
	c.setPrice(333300);
	
	Engine e=new Engine();
	e.setEid(1);
	e.setCc(111);
	
	Engine e1=new Engine();
	e1.setEid(2);
	e1.setCc(222);
	
	c.setEngine(Arrays.asList(e,e1));
	e.setCar(c);
	e1.setCar(c);
   
   et.begin();
	em.persist(e);
	em.persist(e1);

	em.persist(c);
	et.commit();
	
}
}
