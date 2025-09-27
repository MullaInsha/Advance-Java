import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car-Engine");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car c=em.find(Car.class, 1);
	Engine e=new Engine();
	et.begin();
	e.setEid(3);
	e.setCc(0);
	em.persist(e);
	et.commit();
	
	EntityManager em1=emf.createEntityManager();
	et.begin();
	if(c!=null) {
		
		
		c.setEngine(e);
		em1.merge(c);
		System.out.println("changed");
		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
