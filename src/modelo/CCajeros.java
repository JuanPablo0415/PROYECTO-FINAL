/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanp
 */
public class CCajeros {
    
    int id;
    int ndiez;
    int nveinte;
    int ncincuenta;
    int ncien;
    int estado;

    // CONSTRUCTORES
    
    public CCajeros() {
    }

    public CCajeros(int id, int ndiez, int nveinte, int ncincuenta, int ncien, int estado) {
        this.id = id;
        this.ndiez = ndiez;
        this.nveinte = nveinte;
        this.ncincuenta = ncincuenta;
        this.ncien = ncien;
        this.estado = estado;
    }

    // METODOS GET
    
    public int getId() {
        return id;
    }

    public int getNdiez() {
        return ndiez;
    }

    public int getNveinte() {
        return nveinte;
    }

    public int getNcincuenta() {
        return ncincuenta;
    }

    public int getNcien() {
        return ncien;
    }

    public int getEstado() {
        return estado;
    }
    
    
    
    
}//fin de la clase
