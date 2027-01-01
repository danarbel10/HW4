package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {

	// C1.foo() returns its static string after adding one digit to it. Calling it again adds one
	// more digit, so without that last digit we get exactly what the previous call returned.
	@Override
	protected String foo() {
		String withExtraDigit = new C1().foo();
		return withExtraDigit.substring(0, withExtraDigit.length() - 1);
	}
}
