 import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
 
public class details {
public static void main(String[] args) {	
	// second level cache
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Car");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	
	
	et.begin();
	Car c=em.find(Car.class, 3);//select executed
	et.commit();
	
	System.out.println(c.getId());
	System.out.println(c.getName());
	System.out.println(c.getPrice());
	System.out.println("-------------------------");
	
	et.begin();
	Car c1=em.find(Car.class, 3);//select not executed
	et.commit();
	System.out.println(c1.getId());
	System.out.println(c1.getName());
	System.out.println(c1.getPrice());
	System.out.println("-------------------------");
	
	
	
	et.begin();
	Car c2=em.find(Car.class, 1);//select executed
	et.commit();
	System.out.println(c2.getId());
	System.out.println(c2.getName());
	System.out.println(c2.getPrice());
	System.out.println("-------------------------");
	
	
	
	EntityManager em2=emf.createEntityManager();
	EntityTransaction et2=em2.getTransaction();
	
	
	et2.begin();
	Car ec=em2.find(Car.class, 3);//select executed
	et2.commit();
	
	System.out.println(ec.getId());
	System.out.println(ec.getName());
	System.out.println(ec.getPrice());
	System.out.println("-------------------------");
	
	et2.begin();
	Car ec1=em2.find(Car.class, 3);//select not executed
	et2.commit();
	System.out.println(ec1.getId());
	System.out.println(ec1.getName());
	System.out.println(ec1.getPrice());
	System.out.println("-------------------------");
	
	
	
	et2.begin();
	Car ec2=em2.find(Car.class, 1);//select not executed
	et2.commit();
	System.out.println(ec2.getId());
	System.out.println(ec2.getName());
	System.out.println(ec2.getPrice());
	System.out.println("-------------------------");
	
	
}

}
