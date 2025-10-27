/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ari Tech
 */
public class shape {
     int length=8;
    private String color;
    private String name;
    double r=10;
public double getr(){
    return r;
}

 public int getlength(){
     return length;
 }
 public void setcolor(String color){
     this.color=color;
 }
  public String getcolor(){
     return color;
} public void setname(String name){
     this.name=name;
 }
  public String getname(){
     return name;}
public void display(){
    System.out.println(getname());
    System.out.println(getcolor());}}