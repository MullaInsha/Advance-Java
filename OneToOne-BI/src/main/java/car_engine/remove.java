package car_engine;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToOneBi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Engine e=em.find(Engine.class,2);
	if(e!=null) {
		Car c=e.getCar();
		
		c.setEngine(null);
		em.remove(e);
		et.commit();
	}
}
}
