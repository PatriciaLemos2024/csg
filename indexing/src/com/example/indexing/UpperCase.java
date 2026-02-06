package com.example.indexing;

public class UpperCase implements Rules{

	@Override
	public void apply(String word, Result result) {
        if (!word.isEmpty() && Character.isUpperCase(word.charAt(0))) {
            result.incrementUpperCaseCount();
        }
	}

}
