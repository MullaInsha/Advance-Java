import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car-Engine");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car ca=em.find(Car.class,1);			
	Engine c=em.find(Engine.class, 2);
	et.begin();
	if(ca!=null) {
		em.remove(ca);
//		ca.setEngine(null);		
//		em.remove(c);
//		System.out.println("removed");
//		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
