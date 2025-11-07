/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Alima
 */
public class Cliente {
    private String id;
    private String nombre;
    private String direccionContacto;
    private String numeroContacto;
    private int numMascotas;

    public Cliente() {
    }

    public Cliente(String id, String nombre, String direccionContacto, String numeroContacto, int numMascotas) {
        this.id = id;
        this.nombre = nombre;
        this.direccionContacto = direccionContacto;
        this.numeroContacto = numeroContacto;
        this.numMascotas= numMascotas;
    }

    public String getNumeroContacto() {
        return numeroContacto;
    }

    public void setNumeroContacto(String numeroContacto) {
        this.numeroContacto = numeroContacto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccionContacto() {
        return direccionContacto;
    }

    public void setDireccionContacto(String direccionContacto) {
        this.direccionContacto = direccionContacto;
    }

    public int getNumMascotas() {
        return numMascotas;
    }

    public void setNumMascotas(int numMascotas) {
        this.numMascotas = numMascotas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", direccionContacto=").append(direccionContacto);
        sb.append(", numeroContacto=").append(numeroContacto);
        sb.append(", numMascotas=").append(numMascotas);
        sb.append('}');
        return sb.toString();
    }
    
    
}
