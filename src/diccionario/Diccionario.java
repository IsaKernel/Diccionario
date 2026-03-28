/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diccionario;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Diccionario {


    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        HashMap<String, Double> registroNotas = new HashMap<>();
        
        System.out.println("SISTEMA DE REGISTRO DE NOTAS SCSM");
        
        // 1. AGREGAR DATOS (Interactivo)
        boolean continuar = true;
        while (continuar) {
            System.out.print("\nIngrese el nombre del estudiante: ");
            String nombre = sm.nextLine();
            
            System.out.print("Ingrese la nota de " + nombre + ": ");
            double nota = Double.parseDouble(sm.nextLine()); 
            
            registroNotas.put(nombre, nota);
            
            System.out.print("¿Desea agregar otro estudiante? (responda si o no): ");
            String respuesta = sm.nextLine();
            if (respuesta.equalsIgnoreCase("no")) {
                continuar = false;
            }
        }

        // MOSTRAR INFO ALMACENADA
        System.out.println("\nLISTADO FINAL");
        for (Map.Entry<String, Double> reg : registroNotas.entrySet()) {
            System.out.println("Estudiante: " + reg.getKey() + " | Nota: " + reg.getValue());
        }

        //  BÚSQUEDA
        System.out.print("\nIngrese el nombre que desea buscar: ");
        String buscar = sm.nextLine();
        
        if (registroNotas.containsKey(buscar)) {
            System.out.println("La nota de " + buscar + " es: " + registroNotas.get(buscar));
        } else {
            System.out.println("Estudiante no encontrado.");
        }

        sm.close();
    }
}
    
    
