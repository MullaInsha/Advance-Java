package revise;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("revise");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Engine e=em.find(Engine.class,1);
	
	Car c=em.find(Car.class, 2);
	Car c1=em.find(Car.class, 1);
	et.begin();
	List<Engine> engine = c.getEngine();
	engine.remove(e);
	
	List<Engine> engine1 = c1.getEngine();
	engine1.remove(e);
	
	
	//if(e!=null)
		//c.setEngine(null);

	em.remove(e);
	et.commit();
	
}
}
