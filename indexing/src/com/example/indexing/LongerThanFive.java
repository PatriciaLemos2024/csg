package com.example.indexing;

public class LongerThanFive implements Rules{

	@Override
	public void apply(String word, Result result) {
		if (word.length()>5) {
			result.addLongWord(word);
		}
		
	}

}
