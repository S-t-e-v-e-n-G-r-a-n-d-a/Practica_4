package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import model.Modelo;
import view.Vista;

public class Controlador implements ActionListener, Acciones {

    Vista v;
    Modelo m;

    public Controlador(Vista v, Modelo m) {

        this.v = v;
        this.m = m;

        v.btnAnalizar.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        analizar();

    }

    @Override
    public void analizar() {

        String texto = v.txtTexto.getText();

        String expresion = v.txtExpresion.getText();

        ArrayList<String> lista = m.buscar(texto, expresion);

        v.txtNumero.setText("" + lista.size());

        v.txtLista.setText("");

        for (int i = 0; i < lista.size(); i++) {

            v.txtLista.append(lista.get(i) + "\n");

        }

    }

}