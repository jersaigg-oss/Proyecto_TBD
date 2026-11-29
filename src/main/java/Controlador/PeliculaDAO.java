/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Conexion.BD;
import Modelo.Item;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Gemit
 */
public class PeliculaDAO {
    
    public List<Object[]> listar() throws SQLException {
        return BD.consultar("SELECT p.idCatalogo, p.titulo, p.categoria, p.alq_diario, p.director, p.coste, "
                + "(SELECT COUNT(*) FROM Copia_Pelicula cp WHERE cp.idCatalogo = p.idCatalogo) "
                + "FROM Pelicula p ORDER BY p.idCatalogo");
    }

    public void insertar(String titulo, String categoria, BigDecimal alqDiario, String director, BigDecimal coste)
            throws SQLException {
        BD.ejecutar("INSERT INTO Pelicula (titulo, categoria, alq_diario, director, coste) VALUES (?, ?, ?, ?, ?)",
                titulo, categoria, alqDiario, director, coste);
    }

    public void eliminar(int idCatalogo) throws SQLException {
        BD.ejecutar("DELETE FROM Pelicula WHERE idCatalogo = ?", idCatalogo);
    }

    public void agregarCopia(int idCatalogo, int idSucursal) throws SQLException {
        BD.ejecutar("INSERT INTO Copia_Pelicula (idCatalogo, idSucursal) VALUES (?, ?)", idCatalogo, idSucursal);
    }

    /** Copias con estado 'disponible', listas para alquilar. */
    public List<Item> copiasDisponibles() throws SQLException {
        return BD.items("SELECT cp.idPelicula, p.titulo || ' (copia ' || cp.idPelicula || ', sucursal ' "
                + "|| cp.idSucursal || ')' FROM Copia_Pelicula cp "
                + "JOIN Pelicula p ON p.idCatalogo = cp.idCatalogo "
                + "WHERE cp.estado = 'disponible' ORDER BY p.titulo, cp.idPelicula");
    }
    
    
}
