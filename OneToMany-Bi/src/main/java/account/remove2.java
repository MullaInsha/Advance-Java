package account;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove2 {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Account a=em.find(Account.class, 104L);
	if(a!=null) {		
		Bank b=a.getBank();
		a.setBank(null);
		em.merge(a);
		em.remove(b);
		//System.out.println(b.getId());
//		a.setBank(null);
//		em.merge(a);
//		em.remove(a);
		et.commit();
	}
	else {
		System.out.println("not found");
	}
}
}
