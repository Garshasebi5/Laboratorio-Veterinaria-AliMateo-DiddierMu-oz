/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementacion;
import Dao.ClienteDAO;
import Model.Cliente;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Alima
 */

public class ClienteDAOFile implements ClienteDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "cliente.txt";
    private final File archivoCliente;

    public ClienteDAOFile() {
        archivoCliente = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarCliente(Cliente cliente) {
        StringBuilder sb = new StringBuilder();
        sb.append(cliente.getId()).append(DELIMITADOR_ARCHIVO)
          .append(cliente.getNombre()).append(DELIMITADOR_ARCHIVO)
          .append(cliente.getDireccionContacto()).append(DELIMITADOR_ARCHIVO)
          .append(cliente.getNumeroContacto()).append(DELIMITADOR_ARCHIVO)
          .append(cliente.getNumMascotas());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoCliente, true))) {
            bw.write(sb.toString());
            bw.newLine();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al almacenar el cliente: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Cliente consultarCliente(String id) {
        if (!archivoCliente.exists()) {
            return null;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivoCliente))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 5 && parametros[0].equals(id)) {
                    return new Cliente(
                        parametros[0],  // id
                        parametros[1],  // nombre
                        parametros[2],  // direccionContacto
                        parametros[3],  // numeroContacto
                        Integer.parseInt(parametros[4]) // numMascotas
                    );
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        if (!archivoCliente.exists()) {
            return clientes;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivoCliente))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 5) {
                    try {
                        clientes.add(new Cliente(
                            parametros[0],
                            parametros[1],
                            parametros[2],
                            parametros[3],
                            Integer.parseInt(parametros[4])
                        ));
                    } catch (Exception ex) {
                        System.err.println("Línea cliente corrupta ignorada: " + linea);
                        ex.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return clientes;
    }

    @Override
    public boolean eliminarCliente(String id) {
        if (!archivoCliente.exists()) {
            return false;
        }

        File temp = new File("temporal_cliente.txt");
        boolean eliminado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCliente));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 1 && parametros[0].equals(id)) {
                    eliminado = true; // No se escribe esta línea
                } else {
                    bw.write(linea);
                    bw.newLine();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        if (!archivoCliente.delete()) {
            System.err.println("No se pudo borrar el archivo original de clientes");
        }
        if (!temp.renameTo(archivoCliente)) {
            System.err.println("No se pudo renombrar el archivo temporal a cliente.txt");
        }

        return eliminado;
    }

    @Override
    public boolean actualizarCliente(Cliente cliente) {
        // eliminar y volver a guardar el cliente actualizado
        if (eliminarCliente(cliente.getId())) {
            return almacenarCliente(cliente);
        }
        return false;
    }
}

/*public class ClienteDAOFile implements ClienteDAO {
    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "cliente.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoCliente;

    public ClienteDAOFile() {
        archivoCliente = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarCliente(Cliente cliente) {
        StringBuilder sb = new StringBuilder();
        sb.append(cliente.getId());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getDireccionContacto());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNumeroContacto());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNumMascotas());
        
        try {

            escritorArchivo = new FileWriter(archivoCliente, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);
            escritorBuffer.write(sb.toString());
            escritorBuffer.newLine();
            escritorBuffer.close();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error");
        }
        return false;
    }

    @Override
    public Cliente consultarCliente(String id) {
        String linea; //Define una line que recibira registro de la cliente y protege la zona
        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(id)) {
                    String parametros[] = linea.split(",");
                    return (new Cliente(parametros[0], parametros[1],
                            parametros[2], parametros[3], Integer.parseInt(parametros[4])));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Cliente> listarClientes() {
        archivoCliente = new File(FILE_NAME);
        String linea;
        List<Cliente> clientes = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) { //No va a funcionar porque esta diseñado para estudiantes
                String parametros[] = linea.split(",");
                clientes.add(new Cliente(parametros[0], parametros[1],
                            parametros[2], parametros[3], Integer.parseInt(parametros[4])));
            }
            return clientes;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarCliente(String id) {
        String linea;
        archivoCliente = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);

            escritorArchivo = new FileWriter(archivoTemporal, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(id)) {
                    System.out.println("coincide");
                    escritorBuffer.write("");
                } else {
                    escritorBuffer.write(linea);
                    escritorBuffer.newLine();
                }
            }
            escritorBuffer.close();
            lectorBuffer.close();

            escritorBuffer = new BufferedWriter(new FileWriter(archivoCliente));
            lectorBuffer = new BufferedReader(new FileReader(archivoTemporal));
            while ((linea = lectorBuffer.readLine()) != null) {
                escritorBuffer.write(linea);
                escritorBuffer.newLine();
            }
            escritorBuffer.close();
            lectorBuffer.close();
            System.out.println(archivoTemporal.delete());
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error");
            System.out.println(e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (null != lectorArchivo) {
                    lectorArchivo.close();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error");
            }
        }
        return false;
    }

    @Override
    public boolean actualizarCliente(Cliente cliente) {
        archivoCliente = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoCliente);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(cliente.getId())) {
                    lectorBuffer.close();
                    eliminarCliente(cliente.getId());
                    almacenarCliente(cliente);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}*/
