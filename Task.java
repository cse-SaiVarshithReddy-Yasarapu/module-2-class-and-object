class Task {
	static void square(int a){
		int b=a*a;
		System.out.println("Square is "+b);
	}
	static void cube(int a){
		int b=a*a*a;
		System.out.println("Square is "+b);
	}
	static void sqrt(int a){
		for(int i=1;i<a/2;i++){
			if(i*i==a){
				System.out.println("Sqrt is "+i);
			}
		}
	}
	static void cubert(int a){
		for(int i=1;i<a/2;i++){
			if(i*i*i==a){
				System.out.println("Cuberoot is "+i);
			}
		}
	}



	public static void main(String[] args) {

		sqrt(1000000);

		
	}
}
