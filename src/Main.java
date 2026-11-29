/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alma Reyes
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cola colaPrueba = new Cola();

        //  Verificación inicial (cola vacía)
        System.out.println(" Estado inicial de la cola ");
        System.out.println("¿Está vacía?: " + colaPrueba.isEmpty());
        System.out.println("Tamaño inicial: " + colaPrueba.getTamanio());

        // Manejo de excepciones al intentar consultar o retirar en cola vacía
        System.out.println("\n Prueba de excepciones con la cola vacía ");
        try {
            System.out.println("Intentando consultar frente: " + colaPrueba.peek());
        } catch (IllegalStateException e) {
            System.out.println("Mensaje de excepción (peek): " + e.getMessage());
        }

        try {
            System.out.println("Intentando retirar elemento: " + colaPrueba.dequeue());
        } catch (IllegalStateException e) {
            System.out.println("Mensaje de excepción (dequeue): " + e.getMessage());
        }

        // Arreglo con los elementos en orden de llegada
        int[] elementosEntrada = {12, 35, 47};
        System.out.print("\n Ingresando elementos (final / entrada): ");
        for (int i = 0; i < elementosEntrada.length; i++) {
            colaPrueba.enqueue(elementosEntrada[i]);
            System.out.print(elementosEntrada[i] + " ");
        }
        System.out.println();

        // Verificación tras encolar los datos
        System.out.println("\n Estado tras insertar ");
        System.out.println("¿Ahora está vacía?: " + colaPrueba.isEmpty());
        System.out.println("Tamaño actual: " + colaPrueba.getTamanio());
        System.out.println("Elemento al frente (próximo en salir): " + colaPrueba.peek());

        // Primera eliminación desde el frente (punto de salida)
        int atendido = colaPrueba.dequeue();
        System.out.println("\n Primera eliminación (Dequeue) ");
        System.out.println("Elemento retirado del frente: " + atendido);
        System.out.println("Tamaño restante: " + colaPrueba.getTamanio());
        System.out.println("Nuevo elemento al frente: " + colaPrueba.peek());
    }
}