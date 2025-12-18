package com.collectionspgm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Student
{
	int id;
	String name,course;
	public Student(int id, String name, String course) {
		this.id = id;
		this.name = name;
		this.course = course;
	}
	
}
public class Demo {

	public static void main(String[] args) {
		List<Student> slist=new ArrayList<>();
		Student s1=new Student(11,"sandy","Java");
		Student s2=new Student(12,"Lalu","Python");
		Student s3=new Student(13,"Kavish",".Net");
		slist.add(s1);
		slist.add(s2);
		slist.add(s3);
//		slist.add(new Student(13,"Kavish",".Net");
		Iterator itr=slist.iterator();
		while(itr.hasNext()) {
			Student s=(Student)itr.next();
			System.out.println(s.id +"  "+s.name +"  "+s.course);
		}
		
		
		
		
		
	}
		
	}




 