import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class details {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car-Engine");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	et.begin();
	Car c=em.find(Car.class, 3); 
	et.commit();
	
	System.out.println(c.getId());
	System.out.println(c.getName());
	System.out.println(c.getPrice());
	
	System.out.println("Engine");
	Engine e=c.getEngine();

	System.out.println(e.getEid());
	System.out.println(e.getCc());
	
	
}}