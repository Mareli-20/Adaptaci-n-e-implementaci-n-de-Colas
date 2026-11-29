/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colas;

/**
 *
 * @author erika
 */
public class Main {
    public static void main(String[] args) {
        Colas cola = new Colas();

        //Prueba de cuando la cola se encuentra vacia 
        System.out.println("¿Esta vacia? " + cola.estaVacia());
        System.out.println("Tamaño: " + cola.tamanio());
        System.out.println(cola);

        //Prueba de enqueue
        System.out.println("\nAñadiendo datos a la cola (10,20,30)");
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);
        System.out.println(cola);
        System.out.println("¿Esta vacia? " + cola.estaVacia());
        System.out.println("Tamaño: " + cola.tamanio());

        //Prueba de peek
        System.out.println("\nVer frente");
        System.out.println("Frente: " + cola.peek());
        System.out.println("Tamaño de la cola: " + cola.tamanio());

        //Prueba de dequeue
        System.out.println("\nQuitando todos los datos");
        System.out.println("Sale: " + cola.dequeue());
        System.out.println(cola);
        System.out.println("Sale: " + cola.dequeue());
        System.out.println(cola);
        System.out.println("Sale: " + cola.dequeue());
        System.out.println(cola);
        System.out.println("Tamaño: " + cola.tamanio());

        //Prueba de dequeue con la cola vacia
        System.out.println("\nDequeue con cola vacia");
        if (cola.estaVacia()) {
            System.out.println("Error: La cola está vacía");
        } else {
            System.out.println("Sale: " + cola.dequeue());
        }

        //Prueba de peek con la cola vacia
        System.out.println("\nPeek con cola vacia");
        if (cola.estaVacia()) {
            System.out.println("Error: La cola está vacía");
        } else {
            System.out.println("Frente: " + cola.peek());
        }
    }
}