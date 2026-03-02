/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class PokreniServer extends Thread{
    
    private ServerSocket serverskiSoket;
    private boolean kraj = false;
    private static int broj = 0;

    @Override
    public void run() {
        
        try {
            serverskiSoket = new ServerSocket(9000);
            System.out.println("SOKET OTVOREN");
            while(!kraj){
                Socket s = serverskiSoket.accept();
                broj++;
                if(broj>=controller.Controller.getInstance().getLimit()){
                    System.out.println("NE MOZE DA SE POVEZE VISE KLIJENATA");
                    
                }
                else{System.out.println("Povezan je klijent broj: "+ broj);
                ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(s);
                controller.Controller.getInstance().getKlijenti().add(nit);
                    
                nit.start();
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    
}
