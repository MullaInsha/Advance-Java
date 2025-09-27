package account;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class fetch {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Account a=em.find(Account.class,101L);
	if(a!=null)
	{   System.out.println("----------Account-------");
	    System.out.println(a.getAccid());
	    System.out.println(a.getName());
		System.out.println("--------bank--------");
		Bank b=a.getBank();
		System.out.println(b.getId());
		System.out.println(b.getName());
		System.out.println(b.getIfsc());
	}
}
}
