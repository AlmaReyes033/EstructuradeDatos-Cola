/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alma Reyes
 */
public class Cola {
    private Nodo frente;//es el primer elemento y es el punto de salida
    private Nodo final_; //es el ultimo elemento agregado y es el punto de entrada para los nuevos elementos
    private int tamanio;
    
    public Cola(){
        frente = null;
        final_ = null;
        tamanio = 0;
    }
    
    //verificacion si la Cola esta vacia
    public boolean isEmpty(){
        boolean respuesta = (frente == null)? true:false;
        return respuesta;
    }
    
    //saber el tamaño de la Cola
    public int getTamanio(){
        return tamanio;
    }
    
    //agrega un nuevo elemento al final de la Cola
    public void enqueue(int dato){
        Nodo nuevo = new Nodo(dato);
        if(isEmpty()){
            frente = nuevo;
        }else{
            final_.setSiguiente(nuevo);
        }
        final_ = nuevo;
        tamanio++;
    }
    
    //Retira el Nodo del frente (es decir, "frente") y devuelve el valor, el Nodo siguiente pasa a ser frente
    public int dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("La cola esta vacia");
        }
        
        int valor = frente.getDato();
        frente = frente.getSiguiente();//el segundo elemento pasa a ser el nuevo frente
        
        if(frente == null){
            final_ = null; //la Cola queda vacia
        }
        tamanio--;
        return valor;
    }
    
    //este metodo devuelve el valor del frente 
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }
    
    
}

