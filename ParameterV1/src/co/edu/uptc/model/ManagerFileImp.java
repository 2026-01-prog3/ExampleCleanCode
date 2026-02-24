package co.edu.uptc.model;


import co.edu.uptc.interfaces.ModelInterface;

import java.io.File;

public class ManagerFileImp implements ModelInterface {

    @Override
    public String exec() throws Exception {
        return "";
    }

    /**
     * Valida si una ruta existe y coincide con el tipo especificado.
     * @param path     La ruta del sistema a verificar.
     * @param typeFile 0 para validar como Archivo, 1 para validar como Carpeta.
     * @return Un mensaje descriptivo del estado de la validación.
     */
    @Override
    public String validatePath(String path,int typeFile) {
        File file = new File(path);
        String result = "";
        if (typeFile == 1) {
            if (file.exists() && file.isDirectory()) {
                result = "";
            } else {
                result = "La ruta no existe o no es una carpeta.";
            }
        }
        else if (typeFile == 0) {
            if (file.exists() && file.isFile()) {
                result = "La ruta es válida y es un archivo.";
            } else {
                result = "La ruta no existe o no es un archivo.";
            }
        }
        else {
            result = "Error: El tipo de archivo especificado (" + typeFile + ") no es válido.";
        }
        return result;
    }

}
