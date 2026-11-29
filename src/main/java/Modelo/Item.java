/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Gemit
 */
public class Item {
    
    public final int id;
    public final String texto;

    public Item(int id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    @Override
    public String toString() {
        return texto;
    }
    
}
