/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
/**
 *
 * @author Alima
 */
//import co.edu.udea.MVCDAO.modelo.MascotaDTO;
//import co.edu.udea.MVCDAO.negocio.MascotaNegocio;
//import co.edu.udea.MVCDAO.vista.TablaMascotas;
import Model.MascotaDTO;
import Negocio.MascotaNegocio;
import Vista.TablaMascotas;
import javax.swing.JOptionPane;

public class MascotaControlador {

    MascotaNegocio personaNegocio = new MascotaNegocio();

    public void almacenarMascota(String nombre, String raza, String genero, String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*")) || (!raza.matches("[a-zA-Z]*"))) {
            datosErroneos("El nombre y el raza sólo pueden contener letras");
            return;
        }
        if (!(genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (nombre.equals("") || raza.equals("") || genero.equals("") || id.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder almacenar un mascota, intentelo de nuevo.");
            return;
        } else {
            char generoChar = genero.charAt(0);
            MascotaDTO persona = new MascotaDTO(nombre, raza, id, generoChar);
            if (personaNegocio.almacenarMascota(persona) == true) {
                operacionExitosa("Se ha almacenado el mascota");
            } else {
                if (JOptionPane.showConfirmDialog(null, "La persona ya se encuentra registrada, ¿desea"
                        + " actualizar la información con los datos ingresados?", "Mascota existente",
                        JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarMascota(nombre, raza, genero, id);
                }
            }
            return;
        }
    }

    public void consultarMascota(String id) {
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
        MascotaDTO mascota = personaNegocio.consultarMascota(id);
        if (mascota == null) {
            operacionExitosa("El número de id ingresado no coincide con ninguno de "
                    + "los ids registrados");
        } else {
            operacionExitosa("Datos personales:\n\n" + mascota.toString());
        }
    }

    public void eliminarMascota(String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }

        if (personaNegocio.eliminarMascota(id)) {
            operacionExitosa("Se ha eliminado el mascota");
        } else {
            JOptionPane.showMessageDialog(null, "Ningún mascota coincide con el número de id ingresado",
                    "Mascota no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizarMascota(String nombre, String raza, String genero, String id) {
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if ((!nombre.matches("[a-zA-Z ]*")) || (!raza.matches("[a-zA-Z]*"))) {
            datosErroneos("El nombre y la raza sólo pueden contener letras");
            return;
        }
        if (!(genero.equals("M") || genero.equals("F"))) {
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }
        if (!id.matches("[0-9]*")) {
            datosErroneos("El id debe ser un número sin puntos ni comas");
            return;
        }
        if (nombre.equals("") || raza.equals("") || genero.equals("") || id.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe de completar todos los campos para poder actualizar una mascota, intentelo de nuevo.");
            return;
        
        } else {
            char generoChar = genero.charAt(0);
             MascotaDTO persona = new MascotaDTO(nombre, raza, id, generoChar);
            if (personaNegocio.actualizarMascota(persona)) {
                operacionExitosa("Se ha actualizado el mascota");
            } else {
                JOptionPane.showMessageDialog(null, """
                                                    No se ha podido actualizar el mascota
                                                    Por favor verifique si el mascota se encuentra registrado""");
            }
        }
    }

    public void listarMascotas() {
        TablaMascotas ventana = new TablaMascotas();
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
