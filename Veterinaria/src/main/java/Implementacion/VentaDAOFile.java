/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementacion;

import Dao.VentaDAO;
import Model.Venta;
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
public class VentaDAOFile implements VentaDAO {
    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "venta.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoVenta;

    public VentaDAOFile() {
        archivoVenta = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarVenta(Venta venta) {
        StringBuilder sb = new StringBuilder();
        sb.append(venta.getFecha()); //Ojo append no tiene tipo fecha, lo puse como String
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(venta.getValorVenta());
        try {

            escritorArchivo = new FileWriter(archivoVenta, true);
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
    public Venta consultarVenta(String id) {
        String linea;//Define una line que recibira registro de la venta y protege la zona
        try {
            lectorArchivo = new FileReader(archivoVenta);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(id)) {
                    String parametros[] = linea.split(",");
                    return (new Venta(parametros[0], Double.parseDouble(parametros[1])));
    
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Venta> listarVentas() {
        archivoVenta = new File(FILE_NAME);
        String linea;
        List<Venta> ventas = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoVenta);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) { //No va a funcionar porque esta diseñado para estudiantes
                String parametros[] = linea.split(",");
                ventas.add(new Venta(parametros[0], Double.parseDouble(parametros[1])));
            }
            return ventas;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /*@Override
    public boolean eliminarVenta(String ValorVenta) {
        String linea;
        archivoVenta = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoVenta);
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

            escritorBuffer = new BufferedWriter(new FileWriter(archivoVenta));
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
    }*/

    /*@Override
    public boolean actualizarVenta(Venta venta) {
        archivoVenta = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoVenta);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(venta.getValorVenta())) {
                    lectorBuffer.close();
                    eliminarVenta(venta.getValorVenta());
                    almacenarVenta(venta);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }*/
}
