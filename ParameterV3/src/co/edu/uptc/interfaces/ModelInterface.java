package co.edu.uptc.interfaces;

import java.io.FileNotFoundException;

public interface ModelInterface {
    String exec() throws Exception;

    void validaAllPathDirectory(String path) throws FileNotFoundException;
    void validaAllPathFile(String path) throws FileNotFoundException;
}
