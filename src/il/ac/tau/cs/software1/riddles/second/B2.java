package il.ac.tau.cs.software1.riddles.second;

public class B2 {

	// Returns an A2 whose foo gets a string that is made of num + 1 copies of some string,
	// and returns a single copy
	public A2 getA(int num) {
		return new A2() {
			@Override
			public String foo(String str) {
				return str.substring(0, str.length() / (num + 1));
			}
		};
	}
}
