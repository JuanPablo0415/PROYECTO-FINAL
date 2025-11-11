/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.util.ArrayList;
import modelo.*;

/**
 *
 * @author juanp
 */
public class CControlAdmin {

    CConexion con = new CConexion();
    Connection conecta;
    CConsuadmin consulta = new CConsuadmin();

    public CControlAdmin() {
    }

    //----------------------------------METODOS PARA ADMINISTRACION CLIENTES---------------------------\\
    
    public ArrayList listarclientes() {
        conecta = con.conectar();
        ArrayList<CClientes> listaclientes = new ArrayList<>();
        if (conecta != null) {
            listaclientes = consulta.listarclientes(conecta);
            con.desconectar(conecta);
            return listaclientes;
        } else {
            return null;
        }
    }

    public int ingresarcliente(String nombre, String apellido, String telefono, String ciudad, int ncuenta, Double saldo) {
        conecta = con.conectar();
        int valor = consulta.ingresar(conecta, nombre, apellido, telefono, ciudad, ncuenta, saldo);
        con.desconectar(conecta);
        return valor;
    }

    public int editarcliente(int id, String nombre, String apellido, String telefono, String ciudad, int ncuenta, Double saldo) {
        conecta = con.conectar();
        int valor = consulta.editar(conecta, id, nombre, apellido, telefono, ciudad, ncuenta, saldo);
        con.desconectar(conecta);
        return valor;
    }

    public int borrarcliente(int id) {
        conecta = con.conectar();
        int valor=consulta.eliminar(conecta, id);
        con.desconectar(conecta);
        return valor;
    }

    
   public ArrayList <CClientes> buscarclientepornombre(String nombre){
       conecta=con.conectar();
       ArrayList <CClientes> listanombres=new ArrayList<>();
       if(conecta != null){
       listanombres=consulta.buscarclipornombre(conecta, nombre);
       con.desconectar(conecta);
       return listanombres;
       }else{
           return null;
       }
   }
   
    public ArrayList <CClientes> buscarclienteid(int id){
       conecta=con.conectar();
       ArrayList <CClientes> listaid=new ArrayList<>();
       if(conecta != null){
       listaid=consulta.buscarcliporid(conecta, id);
       con.desconectar(conecta);
       return listaid;
       }else{
           return null;
       }
   }
   
    public int consignardinero(int id, double saldo){
        conecta=con.conectar();
        int valor=consulta.consignardinero(conecta, id, saldo);
        con.desconectar(conecta);
        return valor;
    }
    
    public int retirardinero (int id, double saldo){
        conecta=con.conectar();
        int valor=consulta.retirardinero(conecta, id, saldo);
        con.desconectar(conecta);
        return valor;        
    }
    
    
    
     //----------------------------------METODOS PARA ADMINISTRACION CAJEROS-----------------------------\\
    
    
    
    public ArrayList <CCajeros> listaracajeros(){
        conecta=con.conectar();
        ArrayList<CCajeros> listacajeros=new ArrayList<>();
        if(conecta!=null){
            listacajeros=consulta.listarcajeros(conecta);
            con.desconectar(conecta);
            return listacajeros;
        }else{
            return null;
        }
        
    }
    
    
    public boolean ingresarcajero(int ndiez, int nveinte, int ncincuenta, int ncien){
        conecta=con.conectar();
        boolean bandera=consulta.agregarcajero(conecta, ndiez, nveinte, ncincuenta, ncien);
        con.desconectar(conecta);
        return bandera;
    }
    
    public int editarcajero(int id, int ndiez, int nveinte, int ncincuenta, int ncien){
        conecta=con.conectar();
        int valor=consulta.editarcajero(conecta, id, ndiez, nveinte, ncincuenta, ncien);
        con.desconectar(conecta);
        return valor;
    }
    
    
    public int eliminarcajero (int idcaj){
        conecta=con.conectar();
        int valor=consulta.eliminarcajero(conecta, idcaj);
        con.desconectar(conecta);
        return valor;
    }
    
    public int agregarbilletescaj (int idcaj, int ndiez, int nveinte, int ncincuenta, int ncien){
        conecta=con.conectar();
        int valor=consulta.agregarbilletesCaj(conecta, idcaj, ndiez, nveinte, ncincuenta, ncien);
        con.desconectar(conecta);
        return valor;
    }
    
    
    public int quitarbilletescaj (int idcaj, int ndiez, int nveinte, int ncincuenta, int ncien){
        conecta=con.conectar();
        int valor=consulta.quitarbilletescaj(conecta, idcaj, ndiez, nveinte, ncincuenta, ncien);
        con.desconectar(conecta);
        return valor;
    }      
            
}// fin de la clase
