package mits.Student_Portal_Backend;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student_Controller {

	private final Student_Service ss;
	
	public Student_Controller(Student_Service ser) {
		this.ss = ser;
	}
	
	@PostMapping("/register")
	public String register(@RequestBody Student user) {
		ss.register(user);
		return "User registered succuessfully";
	}
	
	public String login(@RequestBody Student user) {
		return ss.login(user.getEmail(),user.getPassword())!=null?"Login Succuessfully":"Invalid";
	}
	
	@GetMapping("/users")
	public List<student> getallusers() {
		return ss.allusers();
	}
	
	//updates
	
	@PutMapping("/update/{id}")
	public Student updateStu(PathVariable Long id,@RequestBody Student st) {
		return ss.login(id,st);
	}
	//delete
	
	public String deletestu(@PathVariable Long id) {
		ss.deleteStudent(id);
		return "Deleted Sucuessfully";
	}
}
