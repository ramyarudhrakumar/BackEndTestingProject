package panCardMock;

class PANCard{
	public static String isValid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true) {
			return "is Valid pan";
		}else {
			return "is valid pan";
		}
	}
}
public class MockingTest {
public static void main(String[] args) {
	System.out.println(PANCard.isValid("ABCDE1234A"));
}
}
