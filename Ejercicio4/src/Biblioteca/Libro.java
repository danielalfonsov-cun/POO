package Biblioteca;
import javax.swing.*;
public class Libro {
    private String titulo;
    private String autor;
    private String ISBN;
    private Boolean disponible;
    public Libro(String titulo,String autor,String ISBN){
        this.titulo = titulo;
        this.autor = autor;
        this.ISBN = ISBN;
        this.disponible = true;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getISBN() {
        return ISBN;
    }
    public Boolean getDisponible() {
        return disponible;
    }
    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
    public void prestar(){
        if(disponible){
            disponible = false;
            JOptionPane.showMessageDialog(null,"El libro " + titulo + " ISBN :" + ISBN + "\n ha sido prestado"  );
        }else{
            JOptionPane.showMessageDialog(null,"El libro " + titulo + " ISBN :" + ISBN + "\n no está disponible"  );
        }
    }//prestar
}
