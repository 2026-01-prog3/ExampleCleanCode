package co.edu.uptc.interfaces;

import java.io.FileNotFoundException;

public interface ModelInterface {
    String exec() throws Exception;

    void validatePath(String path, int typeFile) throws FileNotFoundException;
}
