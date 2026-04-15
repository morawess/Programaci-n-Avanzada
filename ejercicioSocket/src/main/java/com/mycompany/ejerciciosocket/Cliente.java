/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosocket;

/**
 *
 * @author PC
 */
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        String direccionServidor = "localhost";
        int puerto = 5000;

        try (Socket socket = new Socket(direccionServidor, puerto)) {
            System.out.println("Conectado al servidor en " + direccionServidor + ":" + puerto);
            System.out.println("Escribir un mensaje para chatear. Escribir RESOLVE para calcular. Escribir SALIR para terminar.");

            BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
            
            Scanner teclado = new Scanner(System.in);
            String mensajeUsuario;

            while (true) {
                System.out.print("\nVos: ");
                mensajeUsuario = teclado.nextLine();
                
                salidaServidor.println(mensajeUsuario);// envia mensaje al servidor

                String respuesta = entradaServidor.readLine();//lee rta del servidor
                System.out.println("Servidor: " + respuesta);

                if (mensajeUsuario.equalsIgnoreCase("SALIR")) {
                    break;
                }
            }
            
            teclado.close();
            System.out.println("Desconectado.");

        } catch (IOException e) {
            System.out.println("No se pudo conectar al servidor: " + e.getMessage());
            System.out.println("Asegurese de que Servidor.java se este ejecutando primero.");
        }
    }
}
