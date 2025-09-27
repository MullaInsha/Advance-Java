package car_engine;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToOneBi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car c=new Car();
	c.setId(104);
	c.setName("TATA");
	c.setPrice(240000);
	
	Engine e=new Engine();
	e.setEid(1);
	e.setCc(111);
	
	
	c.setEngine(e);
	e.setCar(c);
	
	et.begin();
	em.persist(c);
	em.persist(e);
	et.commit();
}
}
