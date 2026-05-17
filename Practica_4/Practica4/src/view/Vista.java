package view;

import javax.swing.*;

public class Vista extends JFrame {

    public JTextArea txtTexto;
    public JTextField txtExpresion;
    public JTextField txtNumero;
    public JTextArea txtLista;

    public JButton btnAnalizar;

    public Vista() {

        setTitle("Expresiones Regulares");
        setSize(600, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Texto");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        txtTexto = new JTextArea();

        JScrollPane sp1 = new JScrollPane(txtTexto);
        sp1.setBounds(20, 50, 540, 150);
        add(sp1);

        JLabel l2 = new JLabel("Expresion Regular");
        l2.setBounds(20, 220, 150, 30);
        add(l2);

        txtExpresion = new JTextField();
        txtExpresion.setBounds(170, 220, 200, 30);
        add(txtExpresion);

        btnAnalizar = new JButton("Analizar");
        btnAnalizar.setBounds(400, 220, 120, 30);
        add(btnAnalizar);

        JLabel l3 = new JLabel("Numero Encontrado");
        l3.setBounds(20, 270, 170, 30);
        add(l3);

        txtNumero = new JTextField();
        txtNumero.setBounds(190, 270, 100, 30);
        txtNumero.setEditable(false);
        add(txtNumero);

        JLabel l4 = new JLabel("Listado");
        l4.setBounds(20, 320, 100, 30);
        add(l4);

        txtLista = new JTextArea();
        txtLista.setEditable(false);

        JScrollPane sp2 = new JScrollPane(txtLista);
        sp2.setBounds(20, 350, 300, 80);
        add(sp2);

    }

}