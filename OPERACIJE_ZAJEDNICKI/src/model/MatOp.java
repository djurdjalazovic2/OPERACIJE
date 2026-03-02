/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author admin
 */
public class MatOp implements Serializable{
    private int br1;
    private int br2;
    private String operacija;
    private double rezultat;

    public MatOp(){
    }

    public MatOp(int br1, int br2, String operacija, double rezultat) {
        this.br1 = br1;
        this.br2 = br2;
        this.operacija = operacija;
        this.rezultat = rezultat;
    }

    public int getBr1() {
        return br1;
    }

    public void setBr1(int br1) {
        this.br1 = br1;
    }

    public int getBr2() {
        return br2;
    }

    public void setBr2(int br2) {
        this.br2 = br2;
    }

    public String getOperacija() {
        return operacija;
    }

    public void setOperacija(String operacija) {
        this.operacija = operacija;
    }

    public double getRezultat() {
        return rezultat;
    }

    public void setRezultat(double rezultat) {
        this.rezultat = rezultat;
    }
    
    
    
}
