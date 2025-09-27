package car_engine;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToOneBi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Engine e=em.find(Engine.class, 1);
	if(e!=null) {
		System.out.println(e.getEid());
		System.out.println(e.getCc());
		Car c=e.getCar();
		System.out.println("__________Details_______");
		System.out.println(c.getId());
		System.out.println(c.getName());
		System.out.println(c.getPrice());
		
		
		
	}
	else {
		System.out.println("not found");
	}
	}
}
