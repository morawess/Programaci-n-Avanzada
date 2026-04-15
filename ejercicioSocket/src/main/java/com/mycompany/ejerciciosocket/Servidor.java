/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciosocket;

/**
 *
 * @author PC
 */
import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 5000; 

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado. Esperando clientes en el puerto " + puerto + "...");

            Socket socketCliente = serverSocket.accept();
            System.out.println("Cliente conectado desde: " + socketCliente.getInetAddress().getHostAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
            PrintWriter salida = new PrintWriter(socketCliente.getOutputStream(), true);

            String mensajeCliente;

            while ((mensajeCliente = entrada.readLine()) != null) {
      
                System.out.println("Recibido del cliente: " + mensajeCliente);
                if (mensajeCliente.equalsIgnoreCase("SALIR")) {
                    System.out.println("El cliente ha cerrado la conexion.");
                    salida.println("Desconectado del servidor.");
                    break;
                }
                if (mensajeCliente.toUpperCase().startsWith("RESOLVE")) {
                    try {
                        String ecuacion = mensajeCliente.substring(7).replace("\"", "").trim();
                        double resultado = evaluarMatematica(ecuacion);
                        salida.println("Resultado: " + resultado);
                    } catch (Exception e) {
                        salida.println("Error al resolver la ecuacion. Verifica el formato.");
                    }
                } else {
                    salida.println("Servidor recibio: '" + mensajeCliente + "'");
                }
            }
            
            socketCliente.close();
            System.out.println("Servidor apagado.");

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }

    public static double evaluarMatematica(final String str) {
        return new Object() {
            int pos = -1, ch;
            void nextChar() { ch = (++pos < str.length()) ? str.charAt(pos) : -1; }
            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }
            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Inesperado: " + (char)ch);
                return x;
            }
            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm();  
                    else if (eat('-')) x -= parseTerm();  
                    else return x;
                }
            }
            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor(); 
                    else if (eat('/')) x /= parseFactor(); 
                    else return x;
                }
            }
            double parseFactor() {
                if (eat('+')) return parseFactor(); 
                if (eat('-')) return -parseFactor(); 
                double x;
                int startPos = this.pos;
                if (eat('(')) { // paréntesis
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') { // numeros
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Inesperado: " + (char)ch);
                }
                return x;
            }
        }.parse();
    }
}
