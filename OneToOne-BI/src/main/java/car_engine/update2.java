package car_engine;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToOneBi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	Car c=em.find(Car.class, 101);
	if(c!=null) {
		
		Engine e=c.getEngine();
		//e.setEid(101);
		e.setCc(121);
		em.merge(e);
		System.out.println("updated");
		et.commit();
	}
}
}
