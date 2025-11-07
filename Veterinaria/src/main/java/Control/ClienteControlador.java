/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

/**
 *
 * @author Alima
 */
//import co.edu.udea.MVCDAO.modelo.Cliente;
//import co.edu.udea.MVCDAO.negocio.ClienteNegocio;
//import co.edu.udea.MVCDAO.vista.TablaClientes;
import Model.Cliente;
import Negocio.ClienteNegocio;
import Vista.TablaClientes;
import javax.swing.JOptionPane;

public class ClienteControlador {
    //nombres, dirección contacto, número contacto, mascotas a cargo.
    ClienteNegocio clienteNegocio = new ClienteNegocio();

    public void almacenarCliente(String id, String nombre, String numeroContacto, String direccionContacto, int numMascotas) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo puede contener letras");
            return;
        }
        
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (nombre.equals("") || id.equals("") || numeroContacto.equals("") || direccionContacto.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar un cliente, intentelo de nuevo.");
            return;
        } else {
            Cliente cliente = new Cliente(nombre, id, numeroContacto, direccionContacto, numMascotas);
            if (clienteNegocio.almacenarCliente(cliente) == true) {
                operacionExitosa("Se ha almacenado el cliente");
            } else {
                if (JOptionPane.showConfirmDialog(null, "La cliente ya se encuentra registrado, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Cliente existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarCliente(nombre, id, numeroContacto, direccionContacto, numMascotas);
                }
            }
            return;
        }
    }

    public void consultarCliente(String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }
        if (id.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de ingresar un id.");
            return;
        }
        Cliente cliente = clienteNegocio.consultarCliente(id);
        if (cliente == null) {
            operacionExitosa("El número de id ingresado no coincide con ninguno de "
                    + "los ids registrados");
        } else {
            operacionExitosa("Datos clienteles:\n\n" + cliente.toString());
        }
    }

    public void eliminarCliente(String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (clienteNegocio.eliminarCliente(id)) {
            operacionExitosa("Se ha eliminado el cliente");
        } else {
            JOptionPane.showMessageDialog(null, "Ningún cliente coincide con el número de id ingresado",
                    "Cliente no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarCliente(String nombre, String id, String numeroContacto, String direccionContacto, int numMascotas) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*"))) {
            datosErroneos("El nombre sólo pueden contener letras");
            return;
        }
        /*if (!(genero.equals("M") || genero.equals("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }*/
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }
        if (nombre.equals("") || id.equals("") || numeroContacto.equals("") || direccionContacto.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder actualizar un cliente, intentelo de nuevo.");
            return;
        } else {
            Cliente cliente = new Cliente(nombre, id, numeroContacto, direccionContacto, numMascotas);
            if (clienteNegocio.actualizarCliente(cliente)) {
                operacionExitosa("Se ha actualizado el cliente");
            } else {
                JOptionPane.showMessageDialog(null, """
                                                    No se ha podido actualizar el cliente 
                                                    Por favor verifique si el cliente se encuentra registrado""");
            }
        }
    }

    public void listarClientes() {
        TablaClientes ventana = new TablaClientes();
        ventana.llenarTabla();
        ventana.setVisible(true);
    }

    public void operacionExitosa(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    public void datosErroneos(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

}
