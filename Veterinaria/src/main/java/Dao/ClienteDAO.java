/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import Model.Cliente;
import java.util.List;

/**
 *
 * @author Alima
 */
public interface ClienteDAO {
    public boolean almacenarCliente(Cliente cliente);
    public Cliente consultarCliente(String id);
    public List<Cliente> listarClientes();
    public boolean eliminarCliente(String id);//Depende de la venta SIN RESOLVER
    public boolean actualizarCliente(Cliente cliente);
}
