/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementacion;

import Dao.AccesorioDAO;
import Model.Accesorio;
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
public class AccesorioDAOFile implements AccesorioDAO {
     private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "accesorio.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoAccesorio;

    public AccesorioDAOFile() {
        archivoAccesorio = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarAccesorio(Accesorio accesorio) {
        StringBuilder sb = new StringBuilder();
        sb.append(accesorio.getTipo());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(accesorio.getPrecio());
        try {

            escritorArchivo = new FileWriter(archivoAccesorio, true);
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
    public Accesorio consultarAccesorio(String id) {
        String linea; //Define una line que recibira registro de la accesorio y protege la zona
        try {
            lectorArchivo = new FileReader(archivoAccesorio);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(id)) {
                    String parametros[] = linea.split(",");
                    return (new Accesorio(parametros[0], Double.parseDouble(parametros[1])));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Accesorio> listarAccesorios() {
        archivoAccesorio = new File(FILE_NAME);
        String linea;
        List<Accesorio> accesorios = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoAccesorio);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) { 
                String parametros[] = linea.split(",");
                accesorios.add(new Accesorio(parametros[0], Double.parseDouble(parametros[1])));
            }
            return accesorios;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarAccesorio(String id) {
        String linea;
        archivoAccesorio = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoAccesorio);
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

            escritorBuffer = new BufferedWriter(new FileWriter(archivoAccesorio));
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
    public boolean actualizarAccesorio(Accesorio accesorio) {
        archivoAccesorio = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoAccesorio);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(accesorio.getTipo())) {
                    lectorBuffer.close();
                    eliminarAccesorio(accesorio.getTipo());
                    almacenarAccesorio(accesorio);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
