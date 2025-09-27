package student;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.JoinColumn;


@Entity
public class Student {
	
	@Id
	private int id;
	private String name;
	private String email;
//	@JoinTable(joinColumns=@JoinColumn(name="Stu_id"),inverseJoinColumns=@JoinColumn(name="Sub_id"))
	@JoinTable(joinColumns = @JoinColumn(name="stud_id"),inverseJoinColumns = @JoinColumn(name="sub_id"))
	@ManyToMany
	
	List<Subject> subject;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<Subject> getSubject() {
		return subject;
	}
	public void setSubject(List<Subject> subject) {
		this.subject = subject;
	}                                        
}
