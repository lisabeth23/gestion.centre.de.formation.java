/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestioncentredeformation;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.Set;
import java.util.List;

public class Etudiant implements Comparable<Etudiant> {
    private String id;
    private formation maformation;
    private Map<String, ArrayList<Double>> resultats;

    public Etudiant(String id, formation f){
        this.id = id;
        maformation = f;

        resultats = new TreeMap<String, ArrayList<Double>>();
        Set<String> set = f.getModSet();
        for(String s:set){
            resultats.put(s, new ArrayList<Double>());   
        }
    } 

    @Override
    public String toString(){
        return "Etudiant [id=" + id + " , maformation=" + maformation + ", resultats=" + resultats + "]";
    }

    public String getId(){
        return id;
    }

    public formation getmaformation(){
        return maformation;
    }

    public boolean addNote(String s , Double d){
        String S = s.toUpperCase();
        if(resultats.containsKey(S)){
            List<Double> list = resultats.get(S);
            list.add(d);
            return true;
        }
        return false;
    }

    public double average(String s){
        double m = 0; 
        String S = s.toUpperCase();

        if(resultats.containsKey(S)){
            List<Double> list = resultats.get(S);
            int size = list.size();

            if(size > 0){
                for(int i = 0; i < size; i++){
                    m += list.get(i);
                }
                m = m / size;
            }
        }
        return m;
    }

    public Double average(){
        double m = 0;
        int sCoef = 0;
        double mm;

        for(String s : resultats.keySet()){
            mm = average(s);
            int i = maformation.getCeofMod(s); 
            mm = mm * i;

            m += mm; 
            sCoef += i;
        }

        if(sCoef != 0)
            m = m / sCoef;

        return m;
    }

    @Override
    public int compareTo(Etudiant e) {
        return this.id.compareTo(e.id);
    }
}