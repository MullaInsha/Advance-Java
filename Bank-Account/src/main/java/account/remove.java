package account;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Bank b=em.find(Bank.class, 2);
	//Account r=em.find(Account.class, 1234);
	if(b!=null) {
		//List<Account> s=b.getAccount();
		//s.remove(0);
		//em.remove(s);
		em.remove(b);
		System.out.println("removed");
		et.commit();
	}
	else {
		System.out.println("not found");
	}
	
}
}
