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
public class Television extends Dispositivo{
  private int canal;
  //Constructor
  public Television(int canal){
        super("Television");
        this.canal = canal;
    }
  //2doConstructor
    public Television(){
        super("Television");
        canal=2;
    }
  
  //Métodos
  @Override
  public void encender(){
      if(!encendido)
      {
          encendido = true;
          System.out.println("La television esta lista. canal actual " + canal);
      }
      else
      System.out.println("La television ya esta encendida canal actual "+ canal);
  }
  @Override
  public void apagar(){
      if(encendido)
      {
          encendido = false;
          System.out.println("El televisor se ha apagado");
      }
      else
      System.out.println("El televisor ya esta apagado");
  }
  public int subirCanal(){
      if(encendido)
      return canal++;
      else
          System.out.println("La television esta apagada");
      return 0;
  }
}
