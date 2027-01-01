package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Iterates over all the strings in their order, k times
public class B4 implements Iterator<String> {

	private String[] strings;
	private int k;
	private int round = 0;
	private int index = 0;

	public B4(String[] strings, int k) {
		this.strings = strings;
		this.k = k;
	}

	@Override
	public boolean hasNext() {
		return this.round < this.k && this.strings.length > 0;
	}

	@Override
	public String next() {
		if (!hasNext()) {
			throw new NoSuchElementException();
		}
		String result = this.strings[this.index];
		this.index++;
		if (this.index == this.strings.length) {
			this.index = 0;
			this.round++;
		}
		return result;
	}
}
