/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import modelo.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author juanp
 */
public class CControlCajero {
    
   CConexion con=new CConexion();
   Connection conecta;
   CConsuCajero consulta=new CConsuCajero();

    public CControlCajero() {
    }
    
    
     public int retirardinero(int idcli, int ncuenta, int idcaj, int dinero) {
        conecta = con.conectar();
        int valor = consulta.RetirarDineroClienteCajero(conecta, idcli, ncuenta, idcaj, dinero);
        con.desconectar(conecta);
        return valor;
    } 
   
    public String resultado(){
        return consulta.getResultado();
    } 
    
    public HashMap cajero(){
       return consulta.getCajero();
    }
   
    
    
}//fin de la clase
