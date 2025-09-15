package Biblioteca;

import javax.swing.*;

public class LibroFisico extends Libro{
    private String ubicacion;

    public LibroFisico(String titulo,String autor,String ISBN,String ubicacion){
        super(titulo,autor,ISBN);
        this.ubicacion = ubicacion;
    }

    @Override
    public void prestar(){
        if(getDisponible()){
            setDisponible(false);
            JOptionPane.showMessageDialog(null,"El libro físico ' " + getTitulo() + " '\n No ISBN : " + getISBN() +
                    " ha sido prestado exitosamente !\n Puede retirarlo en la siguiente ubicación :\n" + ubicacion);
        }else{
            JOptionPane.showMessageDialog(null,"El libro físico " + getTitulo() + " '\n ISBN : " + getISBN() +"\nNo esta disponible");
        }//else
    }//prestar

}
