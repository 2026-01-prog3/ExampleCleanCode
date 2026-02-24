package co.edu.uptc.presenter;

import co.edu.uptc.interfaces.ModelInterface;
import co.edu.uptc.interfaces.PresenterInterface;
import co.edu.uptc.interfaces.ViewInterface;
import co.edu.uptc.model.ManagerFileImp;
import co.edu.uptc.view.ConsoleView;

import java.io.FileNotFoundException;

public class Runner {
    PresenterInterface presenter;
    ModelInterface model;
    ViewInterface view;

    private void makeMVP(){
        presenter = new MainPresenter();
        model = new ManagerFileImp();

        view = new ConsoleView();
        presenter.setModel(model);
        presenter.setView(view);
        view.setPresenter(presenter);
    }

    public void start(String path){
        makeMVP();
        try {
            model.validatePath(path, 1);
            view.start();
        } catch (FileNotFoundException e) {
            view.showError(e.getMessage());
        }
    }
}
