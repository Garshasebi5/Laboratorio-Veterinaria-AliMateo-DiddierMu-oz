/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementacion;

/**
 *
 * @author Alima
 */
import Dao.MascotaDAO;
import Model.MascotaDTO;
import java.util.List;
//import java.util.Scanner;
import java.io.*;
import javax.swing.JOptionPane;
//import co.edu.udea.MVCDAO.modelo.MascotaDTO;
import java.util.ArrayList;
//import co.edu.udea.MVCDAO.dao.EstudianteDAO;

public class MascotaDAOFile implements MascotaDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "mascota.txt";
    private File archivoMascota;
    
    public MascotaDAOFile() {
        archivoMascota = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarMascota(MascotaDTO mascota) {
        StringBuilder sb = new StringBuilder();
        sb.append(mascota.getNombre()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getRaza()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getEdad()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getTipo()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getId()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getPeso()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getFechaIngreso()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getLugarOrigen()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getGenero()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.getPrecio()).append(DELIMITADOR_ARCHIVO)
          .append(mascota.isEstado());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoMascota, true))) {
            bw.write(sb.toString());
            bw.newLine();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al almacenar la mascota: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public MascotaDTO consultarMascota(String id) {
        if (!archivoMascota.exists()) {
            return null;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivoMascota))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 11 && parametros[4].equals(id)) {
                    return new MascotaDTO(
                        parametros[0],
                        parametros[1],
                        Integer.parseInt(parametros[2]),
                        parametros[3],
                        parametros[4],
                        Double.parseDouble(parametros[5]),
                        parametros[6],
                        parametros[7],
                        parametros[8].charAt(0),
                        Double.parseDouble(parametros[9]),
                        Boolean.parseBoolean(parametros[10])
                    );
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<MascotaDTO> listarMascotas() {
        List<MascotaDTO> mascotas = new ArrayList<>();
        if (!archivoMascota.exists()) {
            return mascotas;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivoMascota))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 11) {
                    try {
                        mascotas.add(new MascotaDTO(
                            parametros[0],
                            parametros[1],
                            Integer.parseInt(parametros[2]),
                            parametros[3],
                            parametros[4],
                            Double.parseDouble(parametros[5]),
                            parametros[6],
                            parametros[7],
                            parametros[8].charAt(0),
                            Double.parseDouble(parametros[9]),
                            Boolean.parseBoolean(parametros[10])
                        ));
                    } catch (Exception ex) {
                        // línea corrupta; saltarla pero registrar en consola
                        System.err.println("Línea mascota corrupta ignorada: " + linea);
                        ex.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return mascotas;
    }

    @Override
    public boolean eliminarMascota(String id) {
        if (!archivoMascota.exists()) {
            return false;
        }
        File temp = new File("temporal_mascota.txt");
        boolean eliminado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(archivoMascota));
             BufferedWriter bw = new BufferedWriter(new FileWriter(temp, false))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] parametros = linea.split(DELIMITADOR_ARCHIVO);
                if (parametros.length >= 5 && parametros[4].equals(id)) {
                    eliminado = true; // no escribir esta línea
                } else {
                    bw.write(linea);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        // sustituir archivo original por temporal
        if (!archivoMascota.delete()) {
            System.err.println("No se pudo borrar archivo original mascota");
        }
        if (!temp.renameTo(archivoMascota)) {
            System.err.println("No se pudo renombrar temporal a mascota.txt");
        }
        return eliminado;
    }

    @Override
    public boolean actualizarMascota(MascotaDTO mascota) {
        // simple: eliminar + almacenar
        if (eliminarMascota(mascota.getId())) {
            return almacenarMascota(mascota);
        }
        return false;
    }
}

/*public class MascotaDAOFile implements MascotaDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final String FILE_NAME = "mascota.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoMascota;

    public MascotaDAOFile() {
        archivoMascota = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarMascota(MascotaDTO mascota) {
        StringBuilder sb = new StringBuilder();
        sb.append(mascota.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getRaza());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getEdad());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getTipo());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getId()); 
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getPeso());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getFechaIngreso());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getLugarOrigen());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getGenero());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getPrecio());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.isEstado());
        try {

            escritorArchivo = new FileWriter(archivoMascota, true);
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
    public MascotaDTO consultarMascota(String id) {
        String linea; //Define una line que recibira registro de la mascota y protege la zona
        try {
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(id)) {
                    String parametros[] = linea.split(",");
                    return (new MascotaDTO(parametros[0], parametros[1],
                            Integer.parseInt(parametros[2]), parametros[3], parametros[4], Double.parseDouble(parametros[5])
                            , parametros[6], parametros[7]
                            , parametros[8].charAt(0), Double.parseDouble(parametros[9]), Boolean.parseBoolean(parametros[10])));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<MascotaDTO> listarMascotas() {
        archivoMascota = new File(FILE_NAME);
        String linea;
        List<MascotaDTO> mascotas = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) { //No va a funcionar porque esta diseñado para estudiantes
                String parametros[] = linea.split(",");
                mascotas.add(new MascotaDTO(parametros[0], parametros[1],
                            Integer.parseInt(parametros[2]), parametros[3], parametros[4], Double.parseDouble(parametros[5])
                            , parametros[6], parametros[7]
                            , parametros[8].charAt(0), Double.parseDouble(parametros[9]), Boolean.parseBoolean(parametros[10])));
            }
            return mascotas;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarMascota(String id) {
        String linea;
        archivoMascota = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoMascota);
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

            escritorBuffer = new BufferedWriter(new FileWriter(archivoMascota));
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
    public boolean actualizarMascota(MascotaDTO mascota) {
        archivoMascota = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascota);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(mascota.getId())) {
                    lectorBuffer.close();
                    eliminarMascota(mascota.getId());
                    almacenarMascota(mascota);
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}*/

