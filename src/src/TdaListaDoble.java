/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

import javax.swing.JTextArea;

/**
 *
 * @author Erdene
 */
public class TdaListaDoble {
    private Nodo p;
    private Nodo u;
    public int claveAux;
    public TdaListaDoble(){
        p = null;
        u = null;
    }
    
    //determinar si la lista esta vacia
    public boolean isListaVacia(){
        return p == null;
    }
    public void insertarPrincipio(Ave informacion){
        Nodo n = new Nodo(informacion);
        if(isListaVacia()){
            p = u = n;
        }else{
            n.der = p;
            p.izq = n;
            p = n;
        }
    }
    //insercion al final
    public void insertarFinal(Ave informacion){
        Nodo n = new Nodo(informacion);
        if(isListaVacia()){
            u = p = n;
        }else{
            u.der = n;
            n.izq = u;
            u = n;
        }
    }
    //buscar un nodo
    public Nodo busquedaNodoPU(int valorBuscado){
        Nodo t = p;
        while(t!=null){
            if((Integer)t.informacion.getClave() == valorBuscado){
                return t;
            }else{
                t = t.der;
            }
        }
        return null;
    }
    public boolean busquedaBooleanaPU (int valorBuscado){
        Nodo t = p;
        while(t!=null){
            if((Integer)t.informacion.getClave() == valorBuscado){
                return true;
            } else{
                t = t.der;
            }
        }
        return false;
    }
    //consultar todos los nodos
    public void consultaGeneralPU(JTextArea txaConsultaGeneral){
        Nodo t = p;
        while(t!=null){
            txaConsultaGeneral.append("\nClave: " + t.informacion.getClave() + "\nEspecie: " + t.informacion.getEspecie() + "\nPeso: " + t.informacion.getPeso() + "\nDiurno: " + t.informacion.isDiurno() + "\nHabitad: " + t.informacion.getHabitad() + "\n---------------");
            t = t.der;
        }
    }
    public void consultaGeneralUP(){
        Nodo t = u;
        while(t!=null){
            System.out.printf("\nClave: %d\nEspecie: %s\nPeso: %.2f\nDiurno: %b\nHabitad: %s\n", t.informacion.getClave(), t.informacion.getEspecie(), t.informacion.getPeso(), t.informacion.isDiurno(), t.informacion.getHabitad());
            t = t.izq;
        }
    }
    //eliminar
    public void eliminar(Nodo t){
        if(t==p && t==u){
            p = u = null;
        } else{
            if(t==p){
                p = p.der;
                p.izq = null;
            } else{
                if(t==u){
                    u = u.izq;
                    u.der = null;
                } else{
                    Nodo anterior = t.izq;
                    Nodo posterior = t.der;
                    anterior.der = posterior;
                    posterior.izq = anterior;
                }
            }
        }
        t = null;
    }
    public void setClaveAux(int clave){
        this.claveAux = clave;
    }
    public int getClaveAux(){
        return claveAux;
    }
}
