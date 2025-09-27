import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car-Engine");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Car c=em.find(Car.class, 2);
	
	

	et.begin();
	if(c!=null) {
		
		
		
		em.remove(c);
		System.out.println("removed");
		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
