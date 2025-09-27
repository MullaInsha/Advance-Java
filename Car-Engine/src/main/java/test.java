import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car-Engine");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	
	
	Car c=new Car();
	c.setId(5);
	c.setName("TATAA");
	c.setPrice(20000000);
	
	Engine e=new Engine();
	e.setEid(5);
	e.setCc(1110);
	c.setEngine(e);
	et.begin();
	em.persist(c);
	et.commit();
	
}
}
