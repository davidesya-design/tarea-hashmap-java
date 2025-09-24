/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;

import java.util.HashMap;
import java.util.Scanner;

public class TareaHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creo el mapa con informacion
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "David");
        informacionPersonal.put("edad", 19);
        informacionPersonal.put("ciudad", "Ibarra");

        System.out.println("Informacion inicial: " + informacionPersonal);

        //ciudad
        String nuevaCiudad;
        do {
            System.out.print("\nIngrese una nueva ciudad: ");
            nuevaCiudad = sc.nextLine();
        } while (nuevaCiudad.isEmpty());
        informacionPersonal.put("ciudad", nuevaCiudad);

        //profesion
        String profesion;
        do {
            System.out.print("Ingrese la profesion: ");
            profesion = sc.nextLine();
        } while (profesion.isEmpty());
        informacionPersonal.put("profesion", profesion);

        //telefono
        if (!informacionPersonal.containsKey("telefono")) {
            String telefono;
            do {
                System.out.print("Ingrese un numero de telefono: ");
                telefono = sc.nextLine();
            } while (telefono.isEmpty());
            informacionPersonal.putIfAbsent("telefono", telefono);
        }

        // edad elimino 
        informacionPersonal.remove("edad");

        // resultado final
        System.out.println("\nInformacion personal");
        System.out.println(informacionPersonal);
        sc.close();
    }
}
