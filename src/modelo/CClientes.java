/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanp
 */
public class CClientes {
    
    int id;
    String nombre;
    String apellido;
    String telefono;
    String ciudad;
    int ncuenta;
    double saldo;
    int estado;
    
    //CONSTRUCTORES

    public CClientes() {
    }

    public CClientes(int id, String nombre, String apellido, String telefono, String ciudad, int ncuenta, double saldo, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.ncuenta = ncuenta;
        this.saldo = saldo;
        this.estado = estado;
    }
    
    
    //METODOS GET

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNcuenta() {
        return ncuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getEstado() {
        return estado;
    }
    
    
    
    
    
    
    
    
}// fin de la clase
