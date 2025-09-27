package many;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("many");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
//	bank b=new bank();
//	b.setId(2);
//	b.setName("HDFC");
//	b.setBranch("Padgha");
//	
//	bank b1=new bank();
//	b1.setId(3);
//	b1.setName("axis");
//	b1.setBranch("Padgha");
	
//	Account a=new Account();
//	a.setAid(103);
//	a.setName("insha");
//	a.setEmail("insha@gmail.com");

	
//	Account a1=new Account();
//	a1.setAid(104);
//	a1.setName("samiha");
//	a1.setEmail("samiha@gmail.com");
//	
//	List<Account> l=Arrays.asList(a,a1);
	bank b=em.find(bank.class,1);
	Account x=em.find(Account.class,104);
	Account x1=em.find(Account.class,103);
	b.setAccount(Arrays.asList(x,x1));
	
	
	et.begin();
	em.persist(b);
//	em.persist(a);
//	em.persist(a1);
	et.commit();
	
	
}
}
