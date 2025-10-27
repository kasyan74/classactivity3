/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ari Tech
 */
public class circle extends shape {
  private double circumference ;
   private double  surfacearea;

public void circumference(){
    this.circumference=2*(Math.PI)*super.r;
}
public void surfacearea(){
    this.surfacearea=(Math.PI)*super.r*Math.pow(r, 2);

}public double getcircumference(){
    return  circumference;
}
public double getsurfacearea(){
    return surfacearea;
}
public void display3(){
  super.display();
     
      System.out.println("circumference:"+getcircumference());
        System.out.println("surfacearea:"+getsurfacearea());
}}
