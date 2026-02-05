/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 *
 * @author Jorge
 */
public abstract class Dispositivo {
    protected boolean encendido;
    private String Nombre;
    //Constructor
    public Dispositivo(String Nombre) {
        this.encendido = false;
        this.Nombre = Nombre;
    }
    //Llamar a los métodos abstractos
    public abstract void encender();
    public abstract void apagar();
    public boolean estaEncendido(){
        return encendido;
    }
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }
    
}
