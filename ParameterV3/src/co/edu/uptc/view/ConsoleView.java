package co.edu.uptc.view;

import co.edu.uptc.interfaces.PresenterInterface;
import co.edu.uptc.interfaces.ViewInterface;

import java.util.Scanner;


public class ConsoleView implements ViewInterface {
    private PresenterInterface presenter;


    @Override
    public void setPresenter(PresenterInterface presenter) {
        this.presenter = presenter;
    }

    @Override
    public void start() {
        System.out.println("------------------------------------------------");
        System.out.println(" Todo bien");
        System.out.println(" Los parametros estan correctos");
        System.out.println("------------------------------------------------");
    }


    @Override
    public void showError(String message) {
        System.err.println("*******************************************");
        System.err.println(message);
        System.err.println("*******************************************");
    }

}



