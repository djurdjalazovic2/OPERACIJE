/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.MatOp;

/**
 *
 * @author admin
 */
public class ModelTabeleOperacije extends AbstractTableModel {
    private List<MatOp> listaOperacija;
    private final String[] kolone = {"BROJ1", "BROJ2","OPERACIJA","REZULTAT"};
    
    public ModelTabeleOperacije(List<MatOp> listaOperacija){
         this.listaOperacija = listaOperacija;

    }

    

    public List<MatOp> getListaOperacija() {
        return listaOperacija;
    }

    public void setListaOperacija(List<MatOp> listaOperacija) {
        this.listaOperacija = listaOperacija;
    }
    
    
    @Override
    public int getRowCount() {
         return listaOperacija.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        MatOp operacija = listaOperacija.get(rowIndex);
        switch (columnIndex) {
            case 0: 
                return operacija.getBr1();
            case 1:
                return operacija.getBr2();
            case 2:
                return operacija.getOperacija();
            case 3:
                return operacija.getRezultat();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
}
