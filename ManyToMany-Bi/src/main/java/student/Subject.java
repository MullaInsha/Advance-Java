package student;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Subject {
@Id
private int sid;
private String name;
private int days;
@ManyToMany(mappedBy="subject",fetch=FetchType.LAZY)

private List<Student> student;
public List<Student> getStudent() {
	return student;
}
public void setStudent(List<Student> student) {
	this.student = student;
}
public int getSid() {
	return sid;
}
public void setSid(int sid) {
	this.sid = sid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getDays() {
	return days;
}
public void setDays(int days) {
	this.days = days;
}

}
