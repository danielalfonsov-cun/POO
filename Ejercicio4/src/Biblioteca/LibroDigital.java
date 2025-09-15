package Biblioteca;

import javax.swing.*;

public class LibroDigital extends Libro{

    private String link;

    public LibroDigital(String titulo,String autor,String ISBN,String link){
        super(titulo,autor,ISBN);
        this.link = link;
    }

    public void prestar(){
        JOptionPane.showMessageDialog(null,"El libro digital ' " + getTitulo() +" ' ISBN : "+ getISBN() +
                " está disponible en el siguiente link de descarga " + link);
    }//prestar

}
