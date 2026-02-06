package com.example.indexing;

import java.util.ArrayList;
import java.util.List;

public class Result {
	private int uppercasecount = 0;
	
    private List<String> wordslongerthanfive = new ArrayList<>();

    public void incrementUpperCaseCount() {
        uppercasecount++;
    }

    public int getUppercasecount() {
		return uppercasecount;
	}

    public List<String> getLongWords() {
		return wordslongerthanfive;
	}

    public void addLongWord(String word) {
    	wordslongerthanfive.add(word);
    }
    
	public void print(String filename) {
        System.out.println("File: " + filename);
        System.out.println("Upper Case word count: " + uppercasecount);
        System.out.println("Words that are longer than 5 characters: " + wordslongerthanfive);
        System.out.println();
    }
}
