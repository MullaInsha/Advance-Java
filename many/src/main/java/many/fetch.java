package many;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("many");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	bank b=em.find(bank.class, 1);
	if(b!=null) {
		List<Account> l=b.getAccount();
		for (Account account : l) {
			System.out.println("-----Account----");
			System.out.println(account.getAid());
			System.out.println(account.getName());
			System.out.println(account.getEmail());
			
		}
	}
}
}
