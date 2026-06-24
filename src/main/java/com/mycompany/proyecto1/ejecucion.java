/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

/**
 *
 * @author Administrador
 */
public class ejecucion {
    public static void main(String[] args) {
        pais brasil    = new pais("Brasil",    5, 22);
        pais argentina = new pais("Argentina", 3, 18);
        pais francia   = new pais("Francia",   2, 16);
        pais alemania  = new pais("Alemania",  4, 20);

        pais españa   = new pais("España",   1, 15);
        pais italia   = new pais("Italia",   4, 18);
        pais portugal = new pais("Portugal", 0, 8);
        pais mexico   = new pais("Mexico",   0, 17);

        grupo grupo1 = new grupo(brasil, argentina, francia, alemania);
        grupo grupo2 = new grupo(españa, italia, portugal, mexico);

        grupo[] grupos = {grupo1, grupo2};

        almacenamiento almacenamiento = new almacenamiento(2);
        almacenamiento.setListaGrupos(grupos);
        almacenamiento.imprimirReporte(almacenamiento.getListaGrupos());
    }
}
