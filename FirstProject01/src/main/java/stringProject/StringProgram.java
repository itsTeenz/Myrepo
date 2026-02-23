package stringProject;

public class StringProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String literal
		String a = "String Literal way ";
		
		//New keyword way
		String ab = new String("New Keyword way");
		
		System.out.println("Values are " + a + " and " + ab);

		//1. charAt - To return character of a string based on index
		System.out.println(a.charAt(2));
		
		//Length method - to return size of the string
		System.out.println(a.length());
		
		//2. concat method
		System.out.println(a.concat(ab).concat(" This is concat test"));
		System.out.println(a);// ie. String is immutable
		
		//3. contains method - to check whether a particular character / word is present in the String. If present returns True, else False
		System.out.println(a.contains("Literal"));
		System.out.println(a.contains(ab));
		
		//4. isEmpty method - to check whether String is empty or not
		System.out.println(a.isEmpty());
		String bb = "";
		System.out.println(bb.isEmpty());
		
		//5. valueOf method - used for String conversion. To convert any datatype into String
		int b = 5;
		System.out.println(String.valueOf(b));
		
	
		String c = "JAVA Program";
		String d = "java Program";
		String e = "JAVA Program";
		
		//6. equals method
		System.out.println(c.equals(e));
		System.out.println(c.equals(d));
		
		//7. equalsIgnoreCase
		System.out.println(c.equalsIgnoreCase(d));
		
		
		
		
		String y = new String("JAVA Program");
		String z = new String("JAVA Program");
		
		System.out.println(c.equals(y));
		
		System.out.println(ab.equals(y));
		System.out.println(c == e ); //equals method compares the value of the objects
		System.out.println(c == y);// as the == checks the object reference, ie. it checks if two variables point to the same memory location
		
		System.out.println(y == z);//output is false as it compares the obj references
		
		//8. toUppercase
		System.out.println(y.toUpperCase());
		
		//9. toLowercase()
		System.out.println(y.toLowerCase());
		
		//10. trim()//removes leading and trailing spaces in the string
		
		String test = " This is a trim test    ";
		System.out.println(test.trim());
		
		//11. subString() To extract part of a string
		System.out.println(y.substring(3));
		System.out.println(y.substring(2, 6));
		
		
	
	}

}
