/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author iektm1-03
 */
public class Ergazomenos {
    long code_e, tmcode;
    int etos;
    String eponimo, name;

  public Ergazomenos(long code_e, String eponimo, String name, int etos, long tmcode){
        this.code_e= code_e;
        this.eponimo= eponimo;
        this.name= name;
        this.etos= etos;
        this.tmcode= tmcode;
    }
    public long getCode_e(){
        return code_e;
    }
    public String getEponimo(){
        return eponimo;
    }
    public String getName(){
        return name;
    }
    public int getEtos(){
        return etos;
    }
    public long getCode(){
        return tmcode;
    }
}
