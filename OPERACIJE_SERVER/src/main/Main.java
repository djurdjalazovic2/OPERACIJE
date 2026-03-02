/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.Scanner;
import server.PokreniServer;

/**
 *
 * @author admin
 */
public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Unesite broj klijenata");
        controller.Controller.getInstance().setLimit(scanner.nextInt());
        PokreniServer ps = new PokreniServer();
        ps.start();
    }
    
}
