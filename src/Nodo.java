/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alma Reyes
 */
public class Nodo {
    //atributos
    private int dato;
    private Nodo siguiente;
    
    //constructor
    public Nodo(int _dato){
        dato = _dato;
        siguiente = null; 
    }
    
    //get y set de dato
    public int getDato(){
        return dato;
    }
    
    public void setDato(int dato){
        this.dato = dato;
    }
    
    //get y set del enlace siguiente
    public Nodo getSiguiente(){
        return siguiente;
    }
    public void setSiguiente(Nodo sig){
        siguiente = sig;
    }
    
    
}
