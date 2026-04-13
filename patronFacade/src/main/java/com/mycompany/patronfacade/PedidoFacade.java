/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.patronfacade;

/**
 *
 * @author PC
 */
public class PedidoFacade {
    private Almacen almacen;
    private PagoService pago;
    private EnvioService envio;

    public PedidoFacade() {
        this.almacen = new Almacen();
        this.pago = new PagoService();
        this.envio = new EnvioService();
    }

    public void procesarCompra(String producto, String tarjeta) {
        System.out.println("Iniciando proceso de compra");
        
        if (almacen.hayStock(producto)) {
            pago.cobrar(tarjeta);
            envio.despachar(producto);
            System.out.println("Compra finalizada con exito");
        } else {
            System.out.println("Error: No hay unidades disponibles.");
        }
    }
}
