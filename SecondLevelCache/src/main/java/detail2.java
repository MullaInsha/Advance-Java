 import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
 
public class detail2 {
public static void main(String[] args) {	

	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();	
	
	et.begin();
//	Query q=em.createQuery("select c from Car c where c.name=?1 ");
	Query q=em.createQuery("select c from Car c where c.name=:name1 ");
	q.setParameter("name1","TATA");	
	et.commit();
	List<Car> l=q.getResultList();
	for (Car car : l) {
		System.out.println(car.getId());
		System.out.println(car.getName());
		System.out.println(car.getPrice());
		System.out.println("-------------------------");
		
	}
	
	
	
	
}

}
