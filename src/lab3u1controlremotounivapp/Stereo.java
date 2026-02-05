/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 *
 * @author Jorge
 */
//La clase entiende de Dispositivo
public class Stereo extends Dispositivo {

    private int volumen;

    //Constructor
    public Stereo() {
        super("Stereo");
        this.volumen = 6;
    }

//Métodos
    @Override
    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("El stereo esta listo");
        } else {
            System.out.println("El stereo ya esta encendida");
        }
    }

    @Override
    public void apagar() {
        if (encendido) {
            encendido = false;
            System.out.println("El stereo se ha apagado");
        } else {
            System.out.println("El stereo ya esta apagado");
        }

    }

    public int subirVolumen(){
        if (estaEncendido()){
            return volumen++;
        } else {
            System.out.println("El stereo esta apagado");
        }
        return 0;
    }
}
