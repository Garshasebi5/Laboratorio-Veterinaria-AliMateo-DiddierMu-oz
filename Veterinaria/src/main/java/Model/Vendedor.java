/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Alima
 */
public class Vendedor {
    private String nombres;
    private String id;
    private char genero;

    public Vendedor() {
    }

    public Vendedor(String nombres, String id, char genero) {
        this.nombres = nombres;
        this.id = id;
        this.genero = genero;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vendedor{");
        sb.append("nombres=").append(nombres);
        sb.append(", id=").append(id);
        sb.append(", genero=").append(genero);
        sb.append('}');
        return sb.toString();
    }
    
}
