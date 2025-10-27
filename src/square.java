/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ari Tech
 */
public class square extends shape {
    private double area;
    private double per;
public void setarea(){
    this.area=2*super.getlength();
}public double getarea(){
    return area;
}

public  void setper(){
    this.per=  per=4*super.getlength();;
}
public double getper(){
    return per;
}

  public void display1(){
         super.display();
      
          System.out.println("the area is:"+getarea());
        System.out.println("the permeter:"+getper());
  } 
}

