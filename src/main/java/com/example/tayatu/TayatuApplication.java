package com.example.tayatu;

import com.example.tayatu.model.Student;
import com.example.tayatu.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class TayatuApplication {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(TayatuApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);

		Student s1  = context.getBean(Student.class);
		Student s2  = context.getBean(Student.class);
		Student s3  = context.getBean(Student.class);


		s1.setRollNo(101);
		s1.setMarks(20);
		s1.setName("SART");

		s2.setRollNo(102);
		s2.setMarks(30);
		s2.setName("SAK");

		s3.setRollNo(103);
		s3.setMarks(40);
		s3.setName("DEV");

		repo.save(s1);
		repo.save(s2);
		repo.save(s3);

//		Student s = repo.findById(101).orElse(new Student());
//		System.out.println(s.getName());

//		List<Student> s_name = repo.findByName("dev");
//		System.out.println(repo.findByName("dev").getFirst().getName());
		System.out.println(repo.findByMarksGreaterThanSeventy(22).getFirst().getName());
		Student firstStudent = repo.findByMarksGreaterThan(22).getFirst();
		System.out.println(firstStudent.getName());
	}

}
