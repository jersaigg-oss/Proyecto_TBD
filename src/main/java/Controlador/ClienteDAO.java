/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Conexion.BD;
import Modelo.Item;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class ClienteDAO {
      
    public List<Object[]> listar() throws SQLException {
        return BD.consultar("SELECT idCliente, nombre, apellido, direccion, "
                + "TO_CHAR(fecha_Reg, 'DD/MM/YYYY'), idSucursal FROM Cliente ORDER BY idCliente");
    }

    public void insertar(String nombre, String apellido, String direccion, int idSucursal) throws SQLException {
        BD.ejecutar("INSERT INTO Cliente (nombre, apellido, direccion, idSucursal) VALUES (?, ?, ?, ?)",
                nombre, apellido, direccion, idSucursal);
    }

    public void actualizar(int id, String nombre, String apellido, String direccion, int idSucursal)
            throws SQLException {
        BD.ejecutar("UPDATE Cliente SET nombre = ?, apellido = ?, direccion = ?, idSucursal = ? "
                + "WHERE idCliente = ?", nombre, apellido, direccion, idSucursal, id);
    }

    public void eliminar(int id) throws SQLException {
        BD.ejecutar("DELETE FROM Cliente WHERE idCliente = ?", id);
    }

    public List<Item> items() throws SQLException {
        return BD.items("SELECT idCliente, nombre || ' ' || apellido FROM Cliente ORDER BY nombre, apellido");
    } 
    
    
     
}
