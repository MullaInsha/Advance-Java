package account;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	Bank bank=em.find(Bank.class, 1);
	et.commit();
	
	if (bank!=null) {
		System.out.println("------bank------");
		System.out.println(bank.getId());
		System.out.println(bank.getName());
		System.out.println(bank.getIfsc());
		
		List<Account> acc=bank.getAccount();
		
		for (Account acc1 : acc) {
			if(acc1.getAccid()==1234) {
				System.out.println("-----Account------");
				System.out.println(acc1.getAccid());
				System.out.println(acc1.getName());
				System.out.println(acc1.getPhone());
			}
			
		}
	} else {
		System.out.println("no bank found and account found");
	}
	
}
}
