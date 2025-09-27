package many;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class remove {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("many");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Account a=em.find(Account.class,101);
	et.begin();
	if(a!=null) {
		List<bank> b=a.getBank();
		for (bank bk : b) {
			List<Account> acc= bk.getAccount();
			acc.remove(a);
			
		}		
		em.remove(a);
		et.commit();
	}
}
}
