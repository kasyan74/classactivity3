/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ari Tech
 */
public class shapemain {
    public static void main(String[] args) {
        System.out.println("welcome to shape class");
        
        cube input=new cube();
        input.setname("cube");
      input.setcolor("black");
        input.setarea1();
        input.setper1();
        input.volume();
       input.display();
     
         square input1=new square();
          input1.setname("rectangle");
          input1.setcolor("blue");
        input1.setarea();
        input1.setper();
     input1.display1();
     circle input2=new circle();
     input2.surfacearea();
     input2.circumference();
       input2.setname("circle");
       input2.setcolor("orange");
       input2.display3();
    
}}
