package Biblioteca;
import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.InputStream;
import java.io.InputStreamReader;
public class Main {
    public static void main(String[] args) throws IOException, ParseException {
        ArrayList<Libro> biblioteca = new ArrayList<>();
            // Leer archivo JSON desde resources
            InputStream inputStream = Main.class.getResourceAsStream("/libros.json");
            if (inputStream == null) {
                JOptionPane.showMessageDialog(null, "No se encontró el archivo libros.json");
                return;
            }
            // Parsear JSON
            JSONParser parser = new JSONParser();
            JSONArray libros = (JSONArray) parser.parse(new InputStreamReader(inputStream, "UTF-8"));
            // Crear objetos Libro y agregarlos a la biblioteca
            for (Object obj : libros) {
                JSONObject libroJSON = (JSONObject) obj;
                String tipo = (String) libroJSON.get("tipo");
                String titulo = (String) libroJSON.get("titulo");
                String autor = (String) libroJSON.get("autor");
                String isbn = (String) libroJSON.get("ISBN");
                if ("fisico".equalsIgnoreCase(tipo)) {
                    String ubicacion = (String) libroJSON.get("ubicacion");
                    biblioteca.add(new LibroFisico(titulo, autor, isbn, ubicacion));
                } else if ("digital".equalsIgnoreCase(tipo)) {
                    String enlace = (String) libroJSON.get("link");
                    biblioteca.add(new LibroDigital(titulo, autor, isbn, enlace));
                }
            }
        while(true) {
            String query = JOptionPane.showInputDialog("Ingrese el TÍTULO o el ISBN del libro (o escriba SALIR):");
            if (query == null || query.equalsIgnoreCase("salir")) {
                JOptionPane.showMessageDialog(null, " Gracias por usar la biblioteca digital.");
                break; // salir
            }
            if (query.equalsIgnoreCase("mostrar")) {
                // Mostrar todos los libros y su estado
                StringBuilder librosEstado = new StringBuilder("Lista de libros:\n");

                for (Libro libro : biblioteca) {
                    librosEstado.append("Título: ").append(libro.getTitulo())
                            .append("\nAutor: ").append(libro.getAutor())
                            .append("\nISBN: ").append(libro.getISBN())
                            .append("\nEstado: ").append(libro.getDisponible() ? "Disponible" : "Prestado")
                            .append("\n------------------------------\n");
                }
                JOptionPane.showMessageDialog(null, librosEstado.toString());
                continue; // Vuelve a pedir al usuario
            }
            if (query.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "No ingresó ningún valor.");
                continue; // vuelve a pedir al usuario
            }
            boolean resultadoQuery = false;
            for (Libro libro : biblioteca) {
                if (libro.getTitulo().equalsIgnoreCase(query.trim()) || libro.getISBN().equalsIgnoreCase(query.trim())) {
                    libro.prestar();
                    resultadoQuery = true;
                    break;
                }//if
            }//for
            if (!resultadoQuery) {
                JOptionPane.showMessageDialog(null, "No se encontró ningún libro con ese título o ISBN");
            }
        }//while
    }
}
