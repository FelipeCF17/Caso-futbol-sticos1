/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

/**
 *
 * @author Administrador
 */
public class almacenamiento {
    private grupo[] listaGrupos;
    private final int nroGrupos;

    public almacenamiento(int nroGrupos) {
        this.nroGrupos = nroGrupos;
        this.listaGrupos = new grupo[nroGrupos];
    }

    public void imprimirReporte(grupo[] listaGrupos) {
        for (int i = 0; i < listaGrupos.length; i++) {
            System.out.println("=== Grupo " + (i + 1) + " ===");
            System.out.println(listaGrupos[i]);
        }
    }

    public grupo[] getListaGrupos() {
        return listaGrupos;
    }

    public void setListaGrupos(grupo[] listaGrupos) {
        this.listaGrupos = listaGrupos;
    }
}
