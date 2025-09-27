//package table;
//
//import javax.persistence.EntityManager;
//import javax.persistence.EntityManagerFactory;
//import javax.persistence.EntityTransaction;
//import javax.persistence.Persistence;
//
//public class test {
//public static void main(String[] args) {
//	EntityManagerFactory emf=Persistence.createEntityManagerFactory("table");
//	EntityManager em=emf.createEntityManager();
//	EntityTransaction et=em.getTransaction();
//	
//	
//	student s1=new student();
//	//s1.setId(2);
//	s1.setName("samiha");
//	s1.setEmail("inshaha@gmail.com");
//	s1.setAddr("padghaaa");
//	//s1.setPhone("989090909");
//	et.begin();
//	//em.persist(s);
//	em.persist(s1);
//	et.commit();
//	
//}
//}
package table;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class test {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("table");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

    
            Student s1 = new Student();
            s1.setName("samihaa");
            s1.setEmail("inaashahaa@gmail.com");
            s1.setAddr("padghaaa");
            s1.setPhone("989090909"); // Uncomment if you want to set phone

            et.begin();
            em.persist(s1);
            et.commit();
      
    }
}
