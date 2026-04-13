/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.patronfacade;

/**
 *
 * @author PC
 */
public class PatronFacade {

    public static void main(String[] args) {
        PedidoFacade compra = new PedidoFacade();
        compra.procesarCompra("Compu", "1234-5678");
    }
}
