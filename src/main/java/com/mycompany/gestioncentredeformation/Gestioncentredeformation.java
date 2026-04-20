/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestioncentredeformation;

/**
 *
 * @author dell
 */
public class Gestioncentredeformation {

    public static void main(String[] args) {
    
        formation f = new formation("F01");
        f.addModCoef("JAVA", 3);
        f.addModCoef("SQL", 2);
        f.addModCoef("ALGO", 4);
        Etudiant e = new Etudiant("ET001", f);
        e.addNote("JAVA", 12.0);
        e.addNote("JAVA", 14.0);

        e.addNote("SQL", 10.0);
        e.addNote("SQL", 16.0);

        e.addNote("ALGO", 8.0);
        e.addNote("ALGO", 10.0);
        e.addNote("ALGO", 12.0);

        System.out.println("Moyenne JAVA : " + e.average("JAVA"));
        System.out.println("Moyenne SQL : " + e.average("SQL"));
        System.out.println("Moyenne ALGO : " + e.average("ALGO"));

        System.out.println("Moyenne générale : " + e.average());

        
        System.out.println(e);
    }
}
   

