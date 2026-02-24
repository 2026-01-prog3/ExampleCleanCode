import co.edu.uptc.presenter.Runner;

public class Main{
    static void main(String[] parameters) {
        startV1(parameters);
    }

    public static void startV1(String[] parameters){
        Runner runner = new Runner();
        if (parameters != null && parameters.length == 1) {
            runner.startV1(parameters[0]);
        } else {
            System.err.println("Cantidad de parametros errada");
            System.out.println("Uso:");
            System.out.println("   java -jar  <Programa.jar> c:\\user\\datos");
        }
    }


}

