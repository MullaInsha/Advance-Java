package account;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class update {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	et.begin();
	
	Account a=em.find(Account.class,101L);
	if(a!=null) {
		a.setName("madiha");
		em.merge(a);
		et.commit();
	}
	else
	{
		System.out.println("not found");
	}
	
	
	
	
}
}
