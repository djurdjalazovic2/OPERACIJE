/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Korisnik;
import transfer.KlijenstskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author admin
 */
public class ObradaKlijentskihZahteva extends Thread {

    private Socket s;
    private Korisnik ulogovaniKorisnik;

    public ObradaKlijentskihZahteva() {
    }

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }

    @Override
    public void run() {

        while (true) {
            KlijenstskiZahtev kz = primiZahtev();
            ServerskiOdgovor so;

            switch (kz.getOperacija()) {
                case operacije.Operacije.LOGIN:
                    this.ulogovaniKorisnik = (Korisnik) kz.getParam();
                    boolean uspeh = ulogujKorisnika();
                    so = new ServerskiOdgovor(uspeh);
                    posaljiOdgovor(so);
                    break;

                case operacije.Operacije.IZRACUNAJ:
                    System.out.println("Racunamo: ");
                    String oNiz = (String) kz.getParam();
                    boolean validacija = proveriIzraz(oNiz);
                    if (validacija) {
                        double rezultat = izracunajOperaciju(oNiz);
                        so = new ServerskiOdgovor(rezultat);
                        posaljiOdgovor(so);
                    } else {
                        double rez  = -12345678;
                        so = new ServerskiOdgovor(rez);
                        posaljiOdgovor(so);

                    }
                    break;
                    
                    
                case operacije.Operacije.ODJAVA:
                    Korisnik k = (Korisnik) kz.getParam();
                    boolean uspesno = odjaviKorisnika(k);
                    so = new ServerskiOdgovor(uspesno);
                    posaljiOdgovor(so);
                    break;
            }

        }
    }

    private KlijenstskiZahtev primiZahtev() {
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            try {
                return (KlijenstskiZahtev) ois.readObject();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private boolean ulogujKorisnika() {
        int brojac = 0;
        List<ObradaKlijentskihZahteva> prijavljeni = controller.Controller.getInstance().getKlijenti();
        System.out.println(prijavljeni.size());
        for (ObradaKlijentskihZahteva klijent : prijavljeni) {
            if (klijent.getUlogovaniKorisnik() != null && klijent.getUlogovaniKorisnik().getUsername().equals(ulogovaniKorisnik.getUsername())) {
                brojac++;
            }
        }

        if (brojac == 1) {
            return true;
        } else {

            prijavljeni.remove(prijavljeni.size() - 1);
            for (ObradaKlijentskihZahteva klijent : prijavljeni) {
                System.out.println(klijent.getUlogovaniKorisnik().getUsername());
            }
            return false;
        }

    }

    public Socket getS() {
        return s;
    }

    public void setS(Socket s) {
        this.s = s;
    }

    public Korisnik getUlogovaniKorisnik() {
        return ulogovaniKorisnik;
    }

    public void setUlogovaniKorisnik(Korisnik ulogovaniKorisnik) {
        this.ulogovaniKorisnik = ulogovaniKorisnik;
    }

    private double izracunajOperaciju(String o) {
        String[] oNiz = o.split(";");
        int br1 = Integer.parseInt(oNiz[0]);
        int br2 = Integer.parseInt(oNiz[1]);
        String op = oNiz[2];

        switch (op) {
            case "+":
                System.out.println("Sabiranje!");
                return br1 + br2;
            case "-":
                System.out.println("Oduzimanje");
                return br1 - br2;
            case "*":
                System.out.println("Mnozenje");
                return br1 * br2;
            case "/":
                System.out.println("Deljenje");
                return (double) br1 / (double) br2;
            case "koren":
                System.out.println("Korenovanje");
                return Math.pow(br1, (double)1/br2);
                
            case "stepen":
                System.out.println("Stepenovanje");
                    return Math.pow(br1, br2);
            default:
                return 0;
        }

    }

    private boolean proveriIzraz(String o) {
        String[] oNiz = o.split(";");
        int br1 = Integer.parseInt(oNiz[0]);
        int br2 = Integer.parseInt(oNiz[1]);
        String op = oNiz[2];

        if (!op.equals("+") && !op.equals("*") && !op.equals("-") && !op.equals("/") && !op.equals("stepen") && !op.equals("koren")) {
            return false;
        }
        return true;
    }

   private boolean odjaviKorisnika(Korisnik k) {

    if (k == null) {
        return false;
    }

    List<ObradaKlijentskihZahteva> klijenti =
            controller.Controller.getInstance().getKlijenti();

    for (int i = 0; i < klijenti.size(); i++) {

        ObradaKlijentskihZahteva kl = klijenti.get(i);

        if (kl.getUlogovaniKorisnik() != null &&
            kl.getUlogovaniKorisnik().getUsername().equals(k.getUsername())) {

            klijenti.remove(i);
            
            for (ObradaKlijentskihZahteva obradaKlijentskihZahteva : klijenti) {
                System.out.println(obradaKlijentskihZahteva.getUlogovaniKorisnik().getUsername());
            }
            return true;
        }
    }

    return false;
}
}
