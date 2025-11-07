/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.Accesorio;
import java.util.List;

/**
 *
 * @author Alima
 */
public interface AccesorioDAO {
    public boolean almacenarAccesorio(Accesorio accesorio);
    public Accesorio consultarAccesorio(String id);
    public List<Accesorio> listarAccesorios();
    public boolean eliminarAccesorio(String id);//Depende de la venta SIN RESOLVER
    public boolean actualizarAccesorio(Accesorio accesorio);
}
