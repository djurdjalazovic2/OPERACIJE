/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;

/**
 *
 * @author admin
 */
public class KlijenstskiZahtev implements Serializable{
    private Object param;
    private int Operacija;

    public KlijenstskiZahtev() {
    }

    public KlijenstskiZahtev(Object param, int Operacija) {
        this.param = param;
        this.Operacija = Operacija;
    }

    public Object getParam() {
        return param;
    }

    public void setParam(Object param) {
        this.param = param;
    }

    public int getOperacija() {
        return Operacija;
    }

    public void setOperacija(int Operacija) {
        this.Operacija = Operacija;
    }
    
    
    
}
