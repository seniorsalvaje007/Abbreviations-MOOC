/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */

import java.util.HashMap;

public class Abbreviations {
    
    private HashMap<String, String> abreviaturas;
    
    public Abbreviations () {
        this.abreviaturas = new HashMap<>();
    }
    
    public void addAbbreviation (String abbreviation, String explanation) {
        this.abreviaturas.put(abbreviation  , explanation);
    }
    
    public boolean hasAbbreviation (String abbreviation) {
        if (this.abreviaturas.containsKey(abbreviation)) {
            return true;
        }
        
        return false;
        
    }
    
    public String findExplanationFor (String abbreviation) {
        
        if (this.abreviaturas.containsKey(abbreviation)) {
            return this.abreviaturas.get(abbreviation);
        }
        
        return null;
        
    }
    
}
