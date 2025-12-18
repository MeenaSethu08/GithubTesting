package com.collectionspgm;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
class Stud
{
	int id;
	String name;
	Stud(int no,String name){
		this.id=no;
		this.name=name;
	}

}
public class DemoArrayList {

	public static void main(String[] args) {
	
		Stud s1=new Stud(11,"Sandy");
		Stud s2=new Stud(12,"Lalu");
		Stud s3=new Stud(13,"Gughan");
		
		List<Stud> slist=new LinkedList<>();
		slist.add(s1);
		slist.add(s2);
		slist.add(s3);
		for(Stud s :slist) {
		System.out.println(s.id+" "+s.name);
			
			
		}
		
		Iterator itr=slist.iterator();
		while(itr.hasNext()) {
			Stud s=(Stud)itr.next();
			System.out.println(s.id+"  "+s.name);
		}
		
		
		
	}
}

//ArrayList------------insert(performance fast)
//



