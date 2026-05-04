/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
public class Nodo {
    Ave informacion;
    Nodo izq;
    Nodo der;
    
    public Nodo(Ave informacion){
        this.informacion = informacion;
        izq = null;
        der = null;
    }
}
