package revise;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

@Entity
public class Engine {
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public int getCc() {
		return cc;
	}
	public void setCc(int cc) {
		this.cc = cc;
	}
	@Id
private int eid;
	private int cc;
	
	@ManyToOne
	@JoinColumn(name="my_id")
	private Car car;

	public Car getCar() {
		return car;
	}
	public void setCar(Car car) {
		this.car = car;
	}
}
