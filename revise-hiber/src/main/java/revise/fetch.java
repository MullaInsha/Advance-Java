package revise;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("revise");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	Engine e=em.find(Engine.class,1);
	et.begin();
	em.remove(e);
	et.commit();
	
	
//	Car car = em.find(Car.class,1);
//	
//	if(car!=null) {		
//	List<Engine> r=car.getEngine();
//		for (Engine e : r) {
//			System.out.println(e.getEid());
//		}
//			et.commit();
//		
//		
//	}
}
}
