package account;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("Bank-Account");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	Bank bank=new Bank();
	bank.setId(2);
	bank.setName("SBI");
	bank.setIfsc("SBI234");
	
	
	Account a1=new Account();
	a1.setAccid(11);
	a1.setName("Minsha");
	a1.setPhone(6578543);
	
	
	Account a2=new Account();
	a2.setAccid(12);
	a2.setName("Msam");
	a2.setPhone(6578543);
	
	Account a3=new Account();
	a3.setAccid(13);
	a3.setName("Mhuzaifa");
	a3.setPhone(6578543);
	
	List<Account> a=new ArrayList();
	a.add(a1);
	a.add(a2);
	a.add(a3);
	
	
	bank.setAccount(a);
	
	
	et.begin();
	em.persist(bank);
	em.persist(a1);
	em.persist(a2);
	em.persist(a3);
	et.commit();
	
	System.out.println("saved");
}
}
