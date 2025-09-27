package account;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("OneToMany-Bi");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Bank bank=new Bank();
	bank.setId(5);
	bank.setName("Axiszzz");
	bank.setIfsc("Axis12356");
	
	
	Account a=new Account();
	a.setAccid(103);
	a.setName("insha");
	a.setPhone(98765433);
	a.setBank(bank);
	
	Account a1=new Account();
	a1.setAccid(104);
	a1.setName("samiha");
	a1.setPhone(987633);
	a1.setBank(bank);
	
	
	List<Account> acc=Arrays.asList(a,a1);	
	bank.setAccount(acc);
	et.begin();
	em.persist(bank);
	em.persist(a);
	em.persist(a1);
	et.commit();
}
}
