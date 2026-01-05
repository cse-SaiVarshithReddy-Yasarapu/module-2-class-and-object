class Student{
	String name;
	int id;
	long contactnumber;

Student(String name,int id, long contactnumber){
	this.name=name;
	this.id=id;
	this.contactnumber=contactnumber;
}

static void display(Student s){
System.out.println(s.name);
}



	// static void create(){
	// 	Student e1=new Student();
	// 	System.out.println("Object has created successfully");
	// }

	// static void insert(Student e1 , String name, int id, long contactnumber){
	// 	e1.name=name;
	// 	e1.id=id;
	// 	e1.contactnumber=contactnumber;
	// }

	// static void read(Student e1){
	// 	System.out.println(e1.id);
	// 	System.out.println(e1.name);
	// 	System.out.println(e1.contactnumber);
	// }

	// static void updatenumber(Student e1,long contactnumber){
	// 	e1.contactnumber=contactnumber;
	// }
	// 	static Student delete(Student s1){
			
	// 		System.out.println("Deleted Object");
	// 		return null;

			
	// 	}

	
}