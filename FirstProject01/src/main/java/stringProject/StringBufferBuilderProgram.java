package stringProject;

public class StringBufferBuilderProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuffer sBuffer = new StringBuffer("This is String Buffer");
		StringBuilder sBuilder = new StringBuilder("This is String Builder");
		
		System.out.println(sBuffer);
		System.out.println(sBuilder);
		
		//1. insert() - to insert a value within the string at a particular index
		
		System.out.println(sBuffer.insert(0, "Pre "));
		System.out.println(sBuffer);
		
		//2. append() 
		System.out.println(sBuilder.append(" Appended to String"));
		
		//3. replace()
		System.out.println(sBuilder);
		System.out.println(sBuilder.replace(0, 5, "replacing String "));
		
		//4. delete()
		System.out.println(sBuilder.delete(0, 3));
		
		//5. reverse()
		System.out.println(sBuilder.reverse());
		
	}

}
