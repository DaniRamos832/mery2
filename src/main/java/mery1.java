/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ALUMNO#
 */

    import java.util.Scanner;

class Animal {

Scanner sc = new Scanner (System.in);

private String nombre;

public void setNombre() { 
System.out.println("Ingrese el nombre: "); 
nombre = sc.nextLine();
}

public String getNombre () { 
return (nombre); 
}

public void sonido () {

System.out.println("Animal hace sonido"); }
}
class Perro extends Animal {
@Override
public void sonido () {
    System.out.println("Guau Guau Guau Guau");
} 
}

class Gato extends Animal {
@Override
public void sonido () { 
    System.out.println("Miau Miau Miau Miau");
}
}
public class mery1 {

public static void main(String[] args) {
    Animal xy = new Animal();
    xy.sonido();

xy = new Perro(); 
xy.sonido();

xy = new Gato(); 
xy.sonido();

}
}

