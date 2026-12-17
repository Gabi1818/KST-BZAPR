package com.mycompany.bzapr_cv14_zavodnici;

public class Bzapr_cv14_zavodnici {

    public static void main(String[] args) {
        StartovniListina startovniListina = new StartovniListina();
        
        startovniListina.pridejZavodnika("Kamil");
        startovniListina.pridejZavodnika("Kalimak", 15.6);
        
        Zavodnik zavodnik = new Zavodnik("Super Kamil");
        startovniListina.pridejZavodnika(zavodnik);
        
        startovniListina.pridejZavodnika("pan kolega Michalek", 12.4);
        
        startovniListina.pridejZavodnika("Exception in thread \"main\" java.lang.NullPointerException: Cannot invoke \"String.length()\" because \"jmeno\" is null\n" +
"    at com.mycompany.bzapr_cv14_zavodnici.Zavodnik.<init>(Zavodnik.java:20)\n" +
"    at com.mycompany.bzapr_cv14_zavodnici.StartovniListina.pridejZavodnika(StartovniListina.java:14)");
        
        startovniListina.nastavCasZavodnika(2, 11.1);
        startovniListina.nastavCasZavodnika(2, 11.5);
        
        System.out.println(startovniListina);
    }
}
