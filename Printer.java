public class Printer{
	void print(String text){
		System.out.println(text);
	}
	void print(int number){
		System.out.println(number);
	}
	void print(double desimal){
		System.out.println(desimal);
	}
	public static void main(String[] args){
		Printer obj = new Printer();
		obj.print("roopesh");
		obj.print(23);
		obj.print(23.44);
	}
}