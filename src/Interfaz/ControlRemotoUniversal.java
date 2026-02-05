/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaz;

import lab3u1controlremotounivapp.Dispositivo;

/**
 *
 * @author Jorge
 */
public class ControlRemotoUniversal{
    private Dispositivo dispositivoActual;
    //Constructor
    public ControlRemotoUniversal(Dispositivo dispositivoActual) {
        this.dispositivoActual = dispositivoActual;
    }
    
    //Métodos
    public void conectar(Dispositivo d){
        if (d == null)
            System.out.println("No hay dispositivo conectado");
        else    
            System.out.println("Control Remoto Universal conectado a: " + d.getNombre());
        this.dispositivoActual = d;
    }
    public void encender(){
        if (dispositivoActual == null)
            System.out.println("No hay dispositivo conectado");
        else
        dispositivoActual.encender();
    }
    public void apagar(){
        if (dispositivoActual == null)
            System.out.println("No hay dispositivo conectado");
        else
        dispositivoActual.apagar();
    }
    public void estado(){
        if (dispositivoActual == null)
        System.out.println("No hay dispositivos");
        else
            System.out.println("Estado de " + dispositivoActual.getNombre() + " Esta " + (dispositivoActual.estaEncendido()?"ENCENDIDO":"APAGADO"));
    }
}
