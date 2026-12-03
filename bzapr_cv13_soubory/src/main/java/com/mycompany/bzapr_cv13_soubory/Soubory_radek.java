package com.mycompany.bzapr_cv13_soubory;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Soubory_radek {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        String original = "cisla.txt";
        BufferedReader buffReader = null;      
        ArrayList<Integer> seznamCisel = new ArrayList();
        
        try{
            buffReader = new BufferedReader(new FileReader(original));
            
            String radek;
            String[] cislaStrNaRadku;
            while((radek = buffReader.readLine()) != null){
                //System.out.println(radek);
                cislaStrNaRadku = radek.split(" ");
                
                System.out.println(Arrays.toString(cislaStrNaRadku));
                
                for (String cisloStr : cislaStrNaRadku) {
                    try{
                        int cislo = Integer.parseInt(cisloStr);
                        seznamCisel.add(cislo);
                    }
                    catch(Exception e){
                        System.out.println("\"" + cisloStr + "\" neni cele cislo");
                    }
                }
            }
        } finally {
            if (buffReader != null)
                buffReader.close();
            
        }
        
        int suma = 0;
        for (Integer cislo : seznamCisel) {
            suma += cislo;
        }
        
        float prumer = Float.NaN;
        if (!seznamCisel.isEmpty()){
            prumer = (float)suma / seznamCisel.size();
        }
        
        if (Float.isNaN(prumer)){
            System.out.println("prumer neexistuje, seznam cisel je prazdny");
        }
        else{
            System.out.println(String.format("prumer: %1.2f", prumer));
        }
    }
}
