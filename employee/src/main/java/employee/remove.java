package employee;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
	public static void main(String[] args) {
		EntityManagerFactory e=Persistence.createEntityManagerFactory("employee");
		EntityManager em=e.createEntityManager();
		EntityTransaction trans=em.getTransaction();
		 
		trans.begin();
		
		Employee f=em.find(Employee.class,3);
		
		if(f!=null) {
			em.remove(f);
		    trans.commit();
			
		}
		else {
			System.out.println("not found");
		}
	}
	
}

