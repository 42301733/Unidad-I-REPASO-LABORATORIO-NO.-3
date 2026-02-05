/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3u1controlremotounivapp;

/**
 *
 * @author Jorge
 */
//La clase extiende de Dispositivo
public class DVR extends Dispositivo{
    private boolean listoParaGrabar;
    //Constructor
    public DVR() {
        super("DVR");
        this.listoParaGrabar = false;
    }
//Métodos
  public void iniciarGrabacion(){
      if(estaEncendido())
      {
          listoParaGrabar = true;
          System.out.println("Listo para grabar");
      }
      else
          System.out.println("El dispositivo no esta encendido");
  }
  
  @Override
  public void encender(){
      if(!encendido)
      {
          encendido = true;
          System.out.println("El DVR esta listo para grabar");
      }
      else
      System.out.println("El DVR ya esta encendido");
  }
  @Override
  public void apagar(){
      if(encendido)
      {
          encendido = false;
          System.out.println("El DVR se ha apagado");
      }
      else
      System.out.println("El DVR ya esta apagado");
  }
}
