/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

/**
 *
 * @author Administrador
 */
public class grupo {
    private final pais pais1;
    private final pais pais2;
    private final pais pais3;
    private final pais pais4;

    public grupo(pais pais1, pais pais2, pais pais3, pais pais4) {
        this.pais1 = pais1;
        this.pais2 = pais2;
        this.pais3 = pais3;
        this.pais4 = pais4;
    }

    @Override
    public String toString() {
        return "Grupo{\n  " + pais1 + "\n  " + pais2 +
               "\n  " + pais3 + "\n  " + pais4 + "\n}";
    }
}
