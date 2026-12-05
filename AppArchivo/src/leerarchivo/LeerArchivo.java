package leerarchivo;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class LeerArchivo {

    public String leer(String nombreArchivo) throws IOException {
        FileInputStream archivo = new FileInputStream(nombreArchivo);
        InputStreamReader conversor = new InputStreamReader(archivo);
        BufferedReader filtro = new BufferedReader(conversor);

        StringBuilder contenido = new StringBuilder();
        String linea = filtro.readLine();

        while (linea != null) {
            contenido.append(linea).append("\n");
            linea = filtro.readLine();
        }

        filtro.close();
        return contenido.toString();
    }
}