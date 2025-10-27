/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ari Tech
 */
public class cube extends shape {
   
 private double area;
private double per;
private double volume;
public void setarea1(){
    this.area=6*super.getlength()+2;
}public double getarea1(){
    return area;
}

public  void setper1(){
    this.per=  per=12*super.getlength();;
}
public double getper1(){
    return per;
}public void volume(){
    this.volume=super.getlength()*Math.pow(super.getlength(), 3);
    
}
public double getvolume(){
    return volume;
}
public void display(){
      super.display();
      
       System.out.println("the area is:"+getarea1());
       
        System.out.println("the permeter:"+getper1());
        System.out.println("the volume is:"+getvolume());
}


}
