/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author juanp
 */
public class CConsuadmin {

    Connection con;
    String query;

    public CConsuadmin() {
    }

    //----------------------------------METODOS PARA ADMINISTRACION CLIENTES---------------------------\\
    public ArrayList<CClientes> listarclientes(Connection con) {
        this.con = con;
        query = "SELECT * FROM clientes";
        ArrayList<CClientes> lista = new ArrayList<>();
        try {
            //preparo la consulta
            PreparedStatement preparar = con.prepareStatement(query);
            //ejecuto la consulta luego de prepararla
            ResultSet resultado = preparar.executeQuery();

            while (resultado.next()) {
                CClientes c = new CClientes(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("apellido"),
                        resultado.getString("telefono"),
                        resultado.getString("ciudad"),
                        resultado.getInt("ncuenta"),
                        resultado.getDouble("saldo"),
                        resultado.getInt("estado")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }
    }

    public int ingresar(Connection con, String nombres, String apellidos, String telefono, String ciudad, Integer ncuenta, Double saldo) {
        this.con = con;

        try {
            String sqlverificar = "SELECT * FROM clientes WHERE telefono= '" + telefono + "'";
            //preparo la consulta
            PreparedStatement verificar = con.prepareStatement(sqlverificar);
            //ejecuto la consulta luego de prepararla
            ResultSet rs = verificar.executeQuery();

            if (rs.next()) {
                //ya existe el cliente
                return 0;
            } else {
                query = "INSERT INTO clientes(id,nombre,apellido,telefono,ciudad,ncuenta,saldo,estado) VALUES (null,'" + nombres + "','" + apellidos + "','" + telefono + "','" + ciudad + "','" + ncuenta + "', '" + saldo + "', '" + 0 + "');";
                PreparedStatement preparar = con.prepareStatement(query);
                //ejecuto la consulta luego de prepararla
                preparar.executeUpdate();
                //fue agregado 
                return 1;
            }

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return -1;
        }
    }

    public int editar(Connection con, int idcli, String nombre, String apellido, String telefono, String ciudad, int ncuenta, double saldo) {
        this.con = con;
        try {
            query = "SELECT estado FROM clientes WHERE id=" + idcli + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE clientes SET estado=1 WHERE id=" + idcli + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cliente en ocupado

                    query = "UPDATE clientes SET nombre='" + nombre + "', apellido='" + apellido + "', telefono='" + telefono + "', ciudad='" + ciudad + "', ncuenta=" + ncuenta + ", saldo=" + saldo + ", estado=" + 0 + " WHERE id=" + idcli + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    preparar2.executeUpdate();
                    return 1;
                } else {
                    return -1;
                }
            } else {
                return 0;
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
        }
    }

    public int eliminar(Connection con, int idcli) {
        this.con = con;
        try {
            query = "SELECT estado FROM clientes WHERE id=" + idcli + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE clientes SET estado=1 WHERE id=" + idcli + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cliente en ocupado

                    query = "DELETE FROM clientes WHERE id=" + idcli + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    preparar2.executeUpdate();
                    return 1;
                    //retorno 1 cuando se ha eliminado el cliente
                } else {
                    return 0;
                    //retorno 0 cuando el cliente esta ocupado
                }
            } else {
                return -1;
                //retorno -1 cuando el cliente no existe
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return -2;
            //retorno -2 cuando existe un error en el sql
        }
    }

    public ArrayList buscarclipornombre(Connection con, String nombre) {
        this.con = con;
        query = "SELECT * FROM clientes WHERE nombre LIKE '%" + nombre + "%';";
        ArrayList<CClientes> listanombres = new ArrayList<>();
        try {
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();

            while (resultado.next()) {
                CClientes c = new CClientes(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("apellido"),
                        resultado.getString("telefono"),
                        resultado.getString("ciudad"),
                        resultado.getInt("ncuenta"),
                        resultado.getDouble("saldo"),
                        resultado.getInt("estado")
                );
                listanombres.add(c);

            }
            System.out.println("Consulta correcta");
            return listanombres;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }

    }

    public ArrayList buscarcliporid(Connection con, int id) {
        this.con = con;
        query = "SELECT * FROM clientes WHERE id=" + id + ";";
        ArrayList<CClientes> listaid = new ArrayList<>();
        try {
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();

            while (resultado.next()) {
                CClientes c = new CClientes(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getString("apellido"),
                        resultado.getString("telefono"),
                        resultado.getString("ciudad"),
                        resultado.getInt("ncuenta"),
                        resultado.getDouble("saldo"),
                        resultado.getInt("estado")
                );
                listaid.add(c);

            }
            System.out.println("Consulta correcta");
            return listaid;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }

    }

    public int consignardinero(Connection con, int idcli, double saldo) {
        this.con = con;
        try {
            query = "SELECT estado FROM clientes WHERE id=" + idcli + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE clientes SET estado=1 WHERE id=" + idcli + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cliente en ocupado

                    query = "SELECT saldo FROM clientes WHERE id=" + idcli + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    ResultSet resultado1 = preparar2.executeQuery();
                    //toma el valor del saldo que tien eel cliente

                    if (resultado1.next()) {
                        double saldofi = resultado1.getDouble("saldo") + saldo;
                        query = "UPDATE clientes SET saldo=" + saldofi + ", estado=0 WHERE id=" + idcli + ";";
                        PreparedStatement preparar3 = con.prepareStatement(query);
                        preparar3.executeUpdate();
                        //nuevoo saldo asignado al cliente y se cambia el estado
                        return 1;

                        //retorno 1 cuando se hizo la consignacion correctamente
                    } else {
                        return -1;
                        //retorno -1 cuando el cliente no existe
                    }
                } else {
                    return 0;
                    //retorno 0 cuando el cliente esta ocupado
                }
            } else {
                return 0;
            }
            //retorno 0 cuando el cliente esta ocupado
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
        }
    }

    public int retirardinero(Connection con, int idcli, double saldo) {
        this.con = con;
        try {
            query = "SELECT estado FROM clientes WHERE id=" + idcli + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE clientes SET estado=1 WHERE id=" + idcli + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cliente en ocupado

                    query = "SELECT saldo FROM clientes WHERE id=" + idcli + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    ResultSet resultado1 = preparar2.executeQuery();
                    //toma el valor del saldo que tien eel cliente

                    if (resultado1.next()) {
                        double saldofi = resultado1.getDouble("saldo") - saldo;
                        query = "UPDATE clientes SET saldo=" + saldofi + ", estado=0 WHERE id=" + idcli + ";";
                        PreparedStatement preparar3 = con.prepareStatement(query);
                        preparar3.executeUpdate();
                        //nuevoo saldo asignado al cliente y se cambia el estado
                        return 1;

                        //retorno 1 cuando se hizo la consignacion correctamente
                    } else {
                        return -1;
                        //retorno -1 cuando el cliente no existe
                    }
                } else {
                    return 0;
                    //retorno 0 cuando el cliente esta ocupado
                }
            } else {
                return 0;
            }
            //retorno 0 cuando el cliente esta ocupado
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
        }
    }
    
    

    //----------------------------------METODOS PARA ADMINISTRACION CAJEROS-----------------------------\\
    
    
    
    public ArrayList<CCajeros> listarcajeros(Connection con) {
        this.con = con;
        query = "SELECT * FROM cajeros";
        ArrayList<CCajeros> lista = new ArrayList<>();
        try {
            //preparo la consulta
            PreparedStatement preparar = con.prepareStatement(query);
            //ejecuto la consulta luego de prepararla
            ResultSet resultado = preparar.executeQuery();

            while (resultado.next()) {
                CCajeros c = new CCajeros(
                        resultado.getInt("id"),
                        resultado.getInt("ndiez"),
                        resultado.getInt("nveinte"),
                        resultado.getInt("ncincuenta"),
                        resultado.getInt("ncien"),
                        resultado.getInt("estado")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }
    }

    public boolean agregarcajero(Connection con, int ndiez, int nveinte, int ncincuenta, int ncien) {
        this.con = con;
        try {
            query = "INSERT INTO cajeros(id,ndiez,nveinte,ncincuenta,ncien,estado) VALUES (null," + ndiez + "," + nveinte + "," + ncincuenta + "," + ncien + ", " + 0 + ");";
            PreparedStatement preparar = con.prepareStatement(query);
            //ejecuto la consulta luego de prepararla
            preparar.executeUpdate();
            //fue agregado 
            return true;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return false;
        }
    }

    public int editarcajero(Connection con, int idcaj, int ndiez, int nveinte, int ncincuenta, int ncien) {
        this.con = con;
        try {
            query = "SELECT estado FROM cajeros WHERE id=" + idcaj + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE cajeros SET estado=1 WHERE id=" + idcaj + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cajero en ocupado

                    query = "UPDATE cajeros SET ndiez=" + ndiez + ", nveinte=" + nveinte + ", ncincuenta=" + ncincuenta + ", ncien=" + ncien + ", estado=0 WHERE id=" + idcaj + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    preparar2.executeUpdate();
                    return 1;
                } else {
                    return -1;
                }
            } else {
                return 0;
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
        }
    }

    public int eliminarcajero(Connection con, int idcaj) {
        this.con = con;
        try {
            query = "SELECT estado FROM cajeros WHERE id=" + idcaj + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") == 0) {
                    query = "UPDATE cajeros SET estado=1 WHERE id=" + idcaj + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cajero ocupado

                    query = "DELETE FROM cajeros WHERE id=" + idcaj + ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    preparar2.executeUpdate();
                    return 1;
                    //retorno 1 cuando se ha eliminado el cajero
                } else {
                    return 0;
                    //retorno 0 cuando el cajero esta ocupado
                }
            } else {
                return -1;
                //retorno -1 cuando el cajero no existe
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return -2;
            //retorno -2 cuando existe un error en el sql
        }

    } 
    
    
     public int agregarbilletesCaj(Connection con, int idcaj, int ndiez, int nveinte, int ncincuenta, int ncien) {
        this.con = con;
        try {
            query = "SELECT estado FROM cajeros WHERE id=" + idcaj + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") ==0) {
                    query = "UPDATE cajeros SET estado=1 WHERE id=" + idcaj + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cajero en ocupado
                    
                    query = "SELECT * FROM cajeros WHERE id=" + idcaj+ ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    ResultSet resultado1 = preparar2.executeQuery();
                    //se lee los billetes que tiene el cajero
                    if (resultado1.next()) {

                        int ndiezf = resultado1.getInt("ndiez") + ndiez;
                        int nveintef = resultado1.getInt("nveinte") + nveinte;
                        int ncincuentaf = resultado1.getInt("ncincuenta") + ncincuenta;
                        int ncienf = resultado1.getInt("ncien") + ncien;

                        query = "UPDATE cajeros SET ndiez=" + ndiezf + ", nveinte=" + nveintef + ", ncincuenta=" + ncincuentaf + ", ncien=" + ncienf + ",estado=0 WHERE id=" + idcaj + ";";
                        PreparedStatement preparar3 = con.prepareStatement(query);
                        preparar3.executeUpdate();
                        //se actualiza finalmente la cantidad de billetes en el cajero y tambien el estado
                        return 1;
                        //retorno 1 cuando se agregan billetes al cajero exitosamente
                    } else {
                        return 0;
                        //retorno 0 cuando el cajero con este id no existe
                    }
                } else {
                    return -1;
                    //retorno -1 cuando el cajero esta ocupado
                }
            } else {
                return 0;
                //retorno 0 cuando el cajero con este id no existe
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
            //retorno -2 cuando hay un error en el sql
        }
    }
     
     
     
     public int quitarbilletescaj(Connection con, int idcaj, int ndiez, int nveinte, int ncincuenta, int ncien) {
        this.con = con;
        try {
            query = "SELECT estado FROM cajeros WHERE id=" + idcaj + ";";
            PreparedStatement preparar = con.prepareStatement(query);
            ResultSet resultado = preparar.executeQuery();
            if (resultado.next()) {
                if (resultado.getInt("estado") ==0) {
                    query = "UPDATE cajeros SET estado=1 WHERE id=" + idcaj + ";";
                    PreparedStatement preparar1 = con.prepareStatement(query);
                    preparar1.executeUpdate();
                    //se pone el cajero en ocupado
                    
                    query = "SELECT * FROM cajeros WHERE id=" + idcaj+ ";";
                    PreparedStatement preparar2 = con.prepareStatement(query);
                    ResultSet resultado1 = preparar2.executeQuery();
                    //se lee los billetes que tiene el cajero
                    if (resultado1.next()) {

                        int ndiezf = resultado1.getInt("ndiez") - ndiez;
                        int nveintef = resultado1.getInt("nveinte") - nveinte;
                        int ncincuentaf = resultado1.getInt("ncincuenta") - ncincuenta;
                        int ncienf = resultado1.getInt("ncien") - ncien;

                        query = "UPDATE cajeros SET ndiez=" + ndiezf + ", nveinte=" + nveintef + ", ncincuenta=" + ncincuentaf + ", ncien=" + ncienf + ",estado=0 WHERE id=" + idcaj + ";";
                        PreparedStatement preparar3 = con.prepareStatement(query);
                        preparar3.executeUpdate();
                        //se actualiza finalmente la cantidad de billetes en el cajero y tambien el estado
                        return 1;
                        //retorno 1 cuando se quitan billetes al cajero exitosamente
                    } else {
                        return 0;
                        //retorno 0 cuando el cajero con este id no existe
                    }
                } else {
                    return -1;
                    //retorno -1 cuando el cajero esta ocupado
                }
            } else {
                return 0;
                //retorno 0 cuando el cajero con este id no existe
            }
        } catch (SQLException ex) {
            System.out.println("Error en el sql.");
            return -2;
            //retorno -2 cuando hay un error en el sql
        }
    } 
    

}//fin de la clase
