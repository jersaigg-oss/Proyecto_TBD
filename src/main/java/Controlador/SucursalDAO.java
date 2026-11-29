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
public class SucursalDAO {
    
    public List<Item> items() throws SQLException {
        return BD.items("SELECT s.idSucursal, s.idSucursal || ' - ' || s.calle || ' (' || cp.ciudad || ')' "
                + "FROM Sucursal s JOIN CodigoPostal cp ON cp.codigo_postal = s.codigo_postal "
                + "ORDER BY s.idSucursal");
    }
    
}
