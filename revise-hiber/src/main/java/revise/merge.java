package revise;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class merge {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("revise");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Car c = em.find(Car.class, 1);
		et.begin();
		if (c != null) {
			List<Engine> engine = c.getEngine();
			for (Engine engine2 : engine) {
				if(engine2.getEid()==1) {
					engine2.setCc(444);
				}
			}
			em.merge(c);
			et.commit();

//		System.out.println(c.getName());
//		Engine e=c.getEngine();
//		 
			// e.setCc(121);
//		 em.merge(c);
//		 em.merge(e);
//		    et.commit();
//		    System.out.println(c.getName());
//		    System.out.println(e.getCc());

		}
	}
}
