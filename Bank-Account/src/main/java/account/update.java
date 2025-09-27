package account;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	et.begin();
	Account r=em.find(Account.class, 3L);
	if(r!=null) {
		r.setName("mullahuz");
		em.merge(r);
		et.commit();
	}
	else {
		System.out.println("not found");
	}
}
}
