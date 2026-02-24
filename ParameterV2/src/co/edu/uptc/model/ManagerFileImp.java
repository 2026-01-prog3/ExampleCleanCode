package co.edu.uptc.model;


import co.edu.uptc.interfaces.ModelInterface;

import java.io.File;
import java.io.FileNotFoundException;

public class ManagerFileImp implements ModelInterface {

    @Override
    public String exec() throws Exception {
        return "";
    }

    /**
     * Valida una ruta según el tipo especificado.
     * * @param path     La ruta del sistema a verificar.
     *
     * @param typeFile 0 para Archivo, 1 para Carpeta.
     * @throws FileNotFoundException    Si la ruta no existe o no coincide con el tipo solicitado.
     * @throws IllegalArgumentException Si el parámetro typeFile no es 0 o 1.
     */
    @Override
    public void validatePath(String path, int typeFile) throws FileNotFoundException {
        File file = new File(path);
        if (typeFile != 0 && typeFile != 1) {
            throw new IllegalArgumentException("El tipo de archivo debe ser 0 (archivo) o 1 (carpeta).");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("La ruta especificada no existe: " + path);
        }
        if (typeFile == 1 && !file.isDirectory()) {
            throw new FileNotFoundException("Se esperaba una carpeta, pero la ruta apunta a un archivo.");
        }
        if (typeFile == 0 && !file.isFile()) {
            throw new FileNotFoundException("Se esperaba un archivo, pero la ruta apunta a una carpeta.");
        }
    }

}
