package com.indivaragroup.resources.read;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadResourceFile {
    public void readResourceFile() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(
                    new FileReader("./screen-shoot")
            );
            while(true){
                String text = reader.readLine();
                if(text==null){
                    break;
                }
                System.out.println(text);
            }

        }catch(Exception e){
            System.out.println("Error reading file");
        }
    }
}
