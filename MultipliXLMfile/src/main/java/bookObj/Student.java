package bookObj;

import java.util.Map;
import java.util.Map.Entry;

public class Student {
	private String name;
	private String email;
	private Map<Integer,Book> book;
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
	

	public Map<Integer, Book> getBook() {
		return book;
	}
	public void setBook(Map<Integer, Book> book) {
		this.book = book;
	}
	public void detail() {
		System.out.println(name);
		System.out.println(email);
		for (Entry<Integer,Book> m : book.entrySet()) {
			//System.out.println(m.getValue().getName());
			m.getValue().see();

			
		}
	}
}
