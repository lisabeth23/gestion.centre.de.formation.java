/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestioncentredeformation;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 *
 * @author dell
 */
public class formation {
    private String id;
    private Map<String,Integer>Mod_Coef;
    
    public formation(String id){
        this.id = id;
        
        Mod_Coef = new TreeMap<String,Integer>();
  
        
    }
    public String getId(){
        return id;
        
    }
    
    public void setId(String id){
        this.id = id;
        
    }
    
    public Map< String , Integer>getMod_Coef(){
        return Mod_Coef;
    }
  public void addModCoef(String s , int i){
  Mod_Coef.put(s.toUpperCase(), i);
  
  }
  public int getCeofMod(String s){
      return Mod_Coef.get(s.toUpperCase());
  }
  public Set  <String> getModSet(){
      return Mod_Coef.keySet();
  }
    
}
