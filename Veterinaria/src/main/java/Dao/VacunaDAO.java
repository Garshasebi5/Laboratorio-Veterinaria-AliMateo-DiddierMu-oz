/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.Vacuna;
import java.util.List;

/**
 *
 * @author Alima
 */
public interface VacunaDAO {
    public boolean almacenarVacuna(Vacuna vacuna);
    public Vacuna consultarVacuna(String id);
    public List<Vacuna> listarVacunas();
    public boolean eliminarVacuna(String id);//Depende de la venta SIN RESOLVER
    public boolean actualizarVacuna(Vacuna vacuna);
}
