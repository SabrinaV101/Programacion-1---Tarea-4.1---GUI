/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.procesardatos;

/**
 *
 * @author Sabrina Vargas
 */
public class ProcesarDatos {

    // Atributos 
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    // Método capturar 
    public void capturarDatos(String m, String n, String a, String c) {
        this.matricula = m;
        this.nombres = n;
        this.apellidos = a;
        this.cuatrimestre = c;
    }

    // Método para devolver los datos en formato legible
    public String presentarDatos() {
        return "Datos del Participante:\n"
                + "Matrícula: " + matricula + "\n"
                + "Nombres: " + nombres + "\n"
                + "Apellidos: " + apellidos + "\n"
                + "Cuatrimestre: " + cuatrimestre;
    }
}