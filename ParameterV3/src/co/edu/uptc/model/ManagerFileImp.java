package co.edu.uptc.model;


import co.edu.uptc.interfaces.ModelInterface;

import java.io.File;
import java.io.FileNotFoundException;

public class ManagerFileImp implements ModelInterface {

    @Override
    public String exec() throws Exception {
        return "";
    }

    @Override
    public void validaAllPathDirectory(String path) throws FileNotFoundException {
        ValidateFile validateFile = new ValidateFile(path,1);
        validateFile.validateAllDirectory();
    }

    @Override
    public void validaAllPathFile(String path) throws FileNotFoundException {
        ValidateFile validateFile = new ValidateFile(path,0);
        validateFile.validateAllFile();
    }

}
