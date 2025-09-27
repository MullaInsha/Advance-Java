package account;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	et.begin();
	Bank r=em.find(Bank.class, 1);
	if(r!=null) {
		r.setName("Hdfc");
	
	
		em.merge(r);
		et.commit();
	}
	else {
		System.out.println("not found");
	}
}
}
