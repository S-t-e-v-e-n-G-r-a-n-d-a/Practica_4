package Principal;

import controller.Controlador;
import model.Modelo;
import view.Vista;

public class Principal {

    public static void main(String[] args) {

        Vista v = new Vista();

        Modelo m = new Modelo();

        Controlador c = new Controlador(v, m);

        v.setVisible(true);

        
    }

}
