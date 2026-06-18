package operators;

public class Logical_Operator {

	public static void main(String[] args) {
		
		int x = 8, y = 10, z = 5;
		
		//value of x and y
		System.out.println("x is " + x + "and y is " + y + "and x is " + x);
		
		//&& operator-->AND
		System.out.println((x<y) && (x>z));
		System.out.println((x>y) && (x>z));
		
	    // || operator---> OR
	    System.out.println((x < y) || (x > z));  
	    System.out.println((x > z) || (y < x));  
	    System.out.println((y < z) || (x < z));  

        // ! operator---> !
	    System.out.println(!(x == y));  // true
	    System.out.println(!(y > z));  // false

	}

}
