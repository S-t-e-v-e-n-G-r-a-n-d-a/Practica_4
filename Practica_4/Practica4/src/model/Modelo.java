package model;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Modelo {

    public ArrayList<String> buscar(String texto, String expresion) {

        ArrayList<String> lista = new ArrayList<String>();

        Pattern p = Pattern.compile(expresion);

        Matcher m = p.matcher(texto);

        while (m.find()) {

            lista.add(m.group());

        }

        return lista;

    }

}