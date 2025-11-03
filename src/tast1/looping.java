package tast1;

public class looping {
	public static void main(String[] args) {
		int salary = 1000000;
		if (salary > 500000) {
			System.out.println(" company boss");
		} else if (salary >= 200000 && salary < 500000) {
			System.out.println("manager");

		} else if (salary >= 100000 && salary < 200000) {
			System.out.println("ass manager");
		} else if (salary >= 50000 && salary < 100000) {
			System.out.println("employee");
		} else if (salary >= 25000 && salary < 50000) {
			System.out.println("cab driver");
		} else {
			System.out.println(" house keeping");
		}
	}

}
