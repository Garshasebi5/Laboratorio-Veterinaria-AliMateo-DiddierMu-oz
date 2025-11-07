/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

/**
 *
 * @author Alima
 */
import Dao.ClienteDAO;
import Implementacion.ClienteDAOFile;
import Model.Cliente;
import java.util.List;




public class ClienteNegocio {

    private ClienteDAO clienteDAO = new ClienteDAOFile();
    
    public ClienteNegocio(){   
    }

    public boolean almacenarCliente(Cliente cliente) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(consultarCliente(cliente.getId())== null){
            clienteDAO.almacenarCliente(cliente);
            return true;
        }
        return false;
    }

    public List<Cliente> listarClientes() { //Houston poseemos problemas
        return clienteDAO.listarClientes();
    }
    
    public Cliente consultarCliente(String id){
        return clienteDAO.consultarCliente(id);
    }
    
    public boolean eliminarCliente(String id){
        if(consultarCliente(id) != null){
            clienteDAO.eliminarCliente(id);
            return true;
        }
        return false;
    }
    
    public boolean actualizarCliente(Cliente cliente){
        if(consultarCliente(cliente.getId()) != null){
            return clienteDAO.actualizarCliente(cliente);
        }
        return false;
    }

}
