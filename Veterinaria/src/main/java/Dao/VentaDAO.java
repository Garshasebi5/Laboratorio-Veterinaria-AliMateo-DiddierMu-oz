/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.Venta;
import java.util.List;

/**
 *
 * @author Alima
 */
public interface VentaDAO {
    public boolean almacenarVenta(Venta venta);
    public Venta consultarVenta(String id);
    public List<Venta> listarVentas();
    //public boolean eliminarVenta(String id);//Depende de la venta SIN RESOLVER
    //public boolean actualizarVenta(Venta venta);
}
