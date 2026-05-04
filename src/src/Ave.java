/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;

/**
 *
 * @author Erdene
 */
public class Ave {
    Integer clave;
    String especie;
    float peso;
    boolean diurno;
    String habitad;
    
    public Ave(){
        
    }
    public Ave(int clave, String especie, float peso, boolean diurno, String habitad){
        this.clave = clave;
        this.especie = especie;
        this.peso = peso;
        this.diurno = diurno;
        this.habitad = habitad;
    }
    public int getClave() {
        return clave;
    }
    public void setClave(int clave) {
        this.clave = clave;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public float getPeso() {
        return peso;
    }
    public void setPeso(float peso) {
        this.peso = peso;
    }
    public boolean isDiurno() {
        return diurno;
    }
    public void setDiurno(boolean diurno) {
        this.diurno = diurno;
    }
    public String getHabitad() {
        return habitad;
    }
    public void setHabitad(String habitad) {
        this.habitad = habitad;
    }
    
}
