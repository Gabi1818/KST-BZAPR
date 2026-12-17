package com.mycompany.bzapr_cv14_zavodnici;

public class Zavodnik {
    private static int startovniCisloPocitadlo = 0;
    
    private final int startovniCislo;
    private final String jmeno;
    private double cas1;
    private double cas2;

    public Zavodnik(String jmeno) {
        this.startovniCislo = startovniCisloPocitadlo++;
        this.jmeno = jmeno;
        this.cas1 = Double.NaN;
        this.cas2 = Double.NaN;
    }

    public Zavodnik(String jmeno, double cas1) {
        this(jmeno);
        this.cas1 = cas1; 
    }
    
    public void nastavCas(double cas){
        if (Double.isNaN(this.cas1)){
            this.cas1 = cas;
        } 
        else if (Double.isNaN(this.cas2)){
            this.cas2 = cas;
        }
    }
    
    public double lepsiCas(){
        return Math.min(cas1, cas2);
    }

    public int getStartovniCislo() {
        return startovniCislo;
    }
    
    

    @Override
    public String toString() {
        return String.format("Zavodnik: %4d %-20.20s %7.2f %7.2f", startovniCislo, jmeno, cas1, cas2);
        //return "Zavodnik{" + "startovniCislo=" + startovniCislo + ", jmeno=" + jmeno + ", cas1=" + cas1 + ", cas2=" + cas2 + '}';
    }
}
