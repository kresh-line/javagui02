/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author iektm1-03
 */
public class Tmima {
    long code;
    String name;
    long ceo;
    
 public  Tmima(long code, String name, long ceo){
        this.code= code;
        this.name= name;
        this.ceo= ceo;
}
    public long getCode(){
        return code;
    }
    public String getName(){
        return name;

    }
  public long getCeo(){
        return ceo;
        
    }    
}
