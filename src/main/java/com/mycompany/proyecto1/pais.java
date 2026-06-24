/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

/**
 *
 * @author Administrador
 */
public class pais {
    private final String nombre;
    private final int copasGanadas;
    private final int nroParticipaciones;

    public pais(String nombre, int copasGanadas, int nroParticipaciones) {
        this.nombre = nombre;
        this.copasGanadas = copasGanadas;
        this.nroParticipaciones = nroParticipaciones;
    }

    @Override
    public String toString() {
        return "Pais{nombre='" + nombre + "', copasGanadas=" + copasGanadas +
               ", nroParticipaciones=" + nroParticipaciones + "}";
    }
}
