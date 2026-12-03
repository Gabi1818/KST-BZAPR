package com.mycompany.bzapr_cv13_soubory;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Bzapr_cv13_soubory {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        String original = "original.txt";
        String kopie = "kopie.txt";
        
        FileReader fileReader = null;
        FileWriter fileWriter = null;
        
        try{
            fileReader = new FileReader(original);
            fileWriter = new FileWriter(kopie);
            
            int cislo;
            while((cislo = fileReader.read()) != -1){
                //System.out.println(cislo);
                System.out.format("%02X", cislo);
                System.out.println("");
                fileWriter.write(cislo);
            }
        } finally {
            if (fileReader != null)
                fileReader.close();
            
            if (fileWriter != null)
                fileWriter.close();
            
        }

    }
}
