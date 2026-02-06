package com.example.indexing;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Missing Files");
            return;
        }

        Index index = new Index();

        for (String filename : args) {
            File file = new File(filename);
            if (file.exists() && file.isFile()) {
                index.process(file);
            } else {
                System.out.println("File Not Found: " + filename);
            }
        }
    }
}
