package com.mycompany.bzapr_cv14_zavodnici;

import java.util.ArrayList;
import java.util.List;

public class StartovniListina {
    private List<Zavodnik> startovniPole = new ArrayList<Zavodnik>();
    
    public void pridejZavodnika(Zavodnik zavodnik){
        startovniPole.add(zavodnik);
    }
    
    public void pridejZavodnika(String jmeno){
        startovniPole.add(new Zavodnik(jmeno));
    }
    
    public void pridejZavodnika(String jmeno, double cas){
        startovniPole.add(new Zavodnik(jmeno, cas));
    }
        
    public boolean nastavCasZavodnika(int startovniCislo, double cas){
        boolean zavodnikExistuje = false;
        for (int i = 0; i < startovniPole.size(); i++){
            if (startovniPole.get(i).getStartovniCislo() == startovniCislo){
                startovniPole.get(i).nastavCas(cas);
                zavodnikExistuje = true;
                break;
            }
        }
        
        return zavodnikExistuje;
    }

    @Override
    public String toString() {
        String vystup = "STARTOVNI LISTINA \n";
        vystup += "-------------------------\n";
        for (Zavodnik zavodnik : startovniPole) {
            vystup += zavodnik.toString();
            vystup += "\n";
        }
        vystup += "-------------------------\n";
        return vystup;
    }
    
    
}
