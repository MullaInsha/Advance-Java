package many;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class merge {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("many");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Account a=em.find(Account.class,103);
	et.begin();
	if(a!=null) {
		List<bank> b=a.getBank();
		for (bank bank : b) {
			bank.setBranch("thane");
		}
	}
	et.commit();
}
}
