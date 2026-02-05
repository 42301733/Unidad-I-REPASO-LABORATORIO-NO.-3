/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3u1controlremotounivapp;

import Interfaz.ControlRemotoUniversal;

/**
 *
 * @author Jorge
 */
public class LAB3U1ControlRemotoUnivApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Television tv = new Television();
        Stereo st = new Stereo();
        DVR dvr = new DVR();
        ControlRemotoUniversal control = new ControlRemotoUniversal(null);
        control.conectar(tv);
        control.estado();
        control.encender();
        tv.subirCanal();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        tv.subirCanal();
        control.encender();
        control.estado();

        control.conectar(st);
        control.estado();
        control.encender();
        st.subirVolumen();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        st.subirVolumen();
        control.encender();
        control.estado();

        control.conectar(dvr);
        control.estado();
        control.encender();
        dvr.iniciarGrabacion();
        control.encender();
        control.apagar();
        control.apagar();
        control.estado();
        dvr.iniciarGrabacion();
        control.encender();
        control.estado();
    }

}
