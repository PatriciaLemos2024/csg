package com.example.indexing;

import java.io.*;

public class Index {
	
	private UpperCase uppercase;
	private LongerThanFive longerthanfive;
	

    public Index() {
		this.uppercase = new UpperCase();
		this.longerthanfive = new LongerThanFive();
	}


	public void process(File file) {
    	
        Result result = new Result();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                for (String word : line.split("\\s+")) {
                	uppercase.apply(word, result);
                	longerthanfive.apply(word, result);	
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        result.print(file.getName());
    }
}

