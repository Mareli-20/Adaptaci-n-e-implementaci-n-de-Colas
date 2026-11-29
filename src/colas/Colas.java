/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colas;

/**
 *
 * @author erika
 */
public class Colas {
    public int tamanio;
    public Nodo cola;
    public Nodo frente;
    
    public boolean estaVacia() {
        if (frente == null) {
            return true;
        } else {
            return false;
        }
    }    
    public void enqueue(int dato){
    Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            frente = nuevo; 
        } else {
            cola.setSiguiente(nuevo);   // se engancha después del último actual
        }
        cola = nuevo;
        tamanio++;
    }
    
    public int dequeue(){
        if(estaVacia()){
            throw new IllegalStateException("La cola está vacía");    
        }
        int dato= frente.getDato();
        frente=frente.getSiguiente();
        if (frente == null) {
            cola = null;         // la cola quedó vacía: también se limpia el final
        }
        tamanio--;
        return dato;
    }
    
    public int peek(){
        if(estaVacia()){
            throw new IllegalStateException("La cola está vacía");    
        }
        return frente.getDato();
    }
    
     public int tamanio(){
        return tamanio;
    }
    
    @Override
    public String toString(){
        String res="frente -> ";
        Nodo actual=frente;
        while(actual!=null){
            res=res+"["+actual.getDato()+"] ";
            actual=actual.getSiguiente();
        }
        res=res+"<- cola";
        return res;
    }
}
        


