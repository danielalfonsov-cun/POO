import javax.swing.*;
public class Main {
    public static int clasificarSalud(double temperatura) {
        if (temperatura >= 36.1 && temperatura <= 37.5) {
            return 1;
        } else if (temperatura >= 37.6 && temperatura <= 38.5) {
            return 2;
        } else if (temperatura >= 38.6 && temperatura <= 39.5) {
            return 3;
        } else if (temperatura > 39.5) {
            return 4;
        } else {
            return 5;
        }
    }
    public static void main(String[] args) {
        String categoria = "Error";
        String nombre = JOptionPane.showInputDialog("Ingrese nombre del paciente :");
        String temperaturaText= JOptionPane.showInputDialog("Ingrese la temperatura del paciente en °C");
        double temperaturaValor = Double.parseDouble(temperaturaText);
        if (temperaturaValor >= 30 && temperaturaValor <= 45) {
            int opcion = clasificarSalud (temperaturaValor);
            categoria = switch (opcion) {
                case 1 -> "Normal";
                case 2 -> "Febrícula";
                case 3 -> "Fiebre moderada";
                case 4 -> "Fiebre alta";
                case 5 -> "Hipotermia";
                default -> categoria;
            };
            JOptionPane.showMessageDialog(null,
                    "Paciente: " + nombre +
                            "\nTemperatura: " + temperaturaValor + " °C" +
                            "\nEstado de salud: " + categoria
            );
        } else {
            JOptionPane.showMessageDialog(null,
                    "Error: la temperatura ingresada (" + temperaturaValor + " °C) está fuera del rango válido (30 - 45 °C).");
        } //else
    }   //main
}