package co.edu.uptc.presenter;

import co.edu.uptc.interfaces.ModelInterface;
import co.edu.uptc.interfaces.PresenterInterface;
import co.edu.uptc.interfaces.ViewInterface;
import co.edu.uptc.model.ManagerFileImp;
import co.edu.uptc.view.ConsoleView;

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

    public void startV1(String path){
        makeMVP();
        String result = model.validatePath(path,1);
        if (result.isBlank())
           view.start();
        else {
            System.err.println(result);
        }
    }
}
