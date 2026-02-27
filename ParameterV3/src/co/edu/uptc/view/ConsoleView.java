package co.edu.uptc.view;

import co.edu.uptc.interfaces.PresenterInterface;
import co.edu.uptc.interfaces.ViewInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;


public class ConsoleView implements ViewInterface {
    private PresenterInterface presenter;

  private  Map<Integer, Runnable> options = new HashMap();
    @Override
    public void setPresenter(PresenterInterface presenter) {
        this.presenter = presenter;
    }

    @Override
    public void start() {
        MenuCli menuCli = new MenuCli();
        fillActions();
        while (true) {
            int opt = menuCli.start();
            options.get(opt).run();

        }
    }

    public void fillActions(){

        options.put(1,()->exectOption1());
        options.put(2,()->System.out.println("entro 1"));
        options.put(3,()->System.out.println("entro 2"));
        options.put(4,()->System.out.println("entro 3"));
        options.put(5,()->System.exit(0));

    }


    private void exectOption1(){
        System.out.println("Entro a la 111111111111111");
    }

    @Override
    public void showError(String message) {
        System.err.println("*******************************************");
        System.err.println(message);
        System.err.println("*******************************************");
    }

}



