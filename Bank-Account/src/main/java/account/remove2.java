package account;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Bank b=em.find(Bank.class, 1);
	Account r=em.find(Account.class, 2234L);
	if(b!=null && r!=null) {
		List<Account> s=b.getAccount();
		s.remove(r);
	     em.remove(r);
		//em.remove(b);
		System.out.println("removed");
		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
