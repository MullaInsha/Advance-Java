package car_engine;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToOneBi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car c=em.find(Car.class, 101);
	if(c!=null) {
		System.out.println("__________Details_______");
		System.out.println(c.getId());
		System.out.println(c.getName());
		System.out.println(c.getPrice());
		Engine e=c.getEngine();
		System.out.println(e.getEid());
		System.out.println(e.getCc());
		
	}
	else {
		System.out.println("not found");
	}
	}
}
