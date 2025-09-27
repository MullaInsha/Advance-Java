package first;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class student {

@EmbeddedId
private StudentId sid;
public StudentId getSid() {
	return sid;
}
public void setSid(StudentId sid) {
	this.sid = sid;
}
private String name;

private long phone;

public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public long getPhone() {
	return phone;
}
public void setPhone(long phone) {
	this.phone = phone;
}


}
