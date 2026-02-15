package com.mycompany.operaciones;

public class Division extends Operacion {
    
      public Division (double a, double  b){
        super (a,b);
        
    }
    
    public double calcular(){
        return a/b;
    }
    
    public String nombre(){
        return "Division";
    }
}