package mits.Student_Portal_Backend;

import org.springframework.stereotype.Service;

@Service
public class Student_Service {

	private final Student_Repo sr = null;
	public Student_Service(Student_Repo repo) {
		// TODO Auto-generated constructor stub
		this.sr=repo;
	}
	//insert
	//register
	public Student register(Student stu) {
		return sr.save(stu);
		
	}
	//login
	public Student login(String email,String password) {
		Student user = sr.findbyEmail(email);
		return (user!=null && user.getPassword().equals(password))? user :null;
	}
	
	public List<Student> allusers(){
		return sr.findAll();
		}
	
	public Student updateStudent(Long id,Student s) {
		Student existing = sr.findbyiId(id).orElse(null);
		if(existing != null) {
			existing.setName(s.getName());
			existing.setEmail(s.getEmail());
			existing.setPassword(s.getPassword());
			
			return sr.save(existing);
		}
		return null;
	}
	
	public void deleteStudent(Long id) {
		sr.deleteById(id);
	}
}
