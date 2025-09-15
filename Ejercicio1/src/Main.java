import javax.swing.*;

public class Main {

    public static double calcular(double precio, double descuento) {
        double precioFinal = precio - (precio * descuento / 100);
        return precioFinal;
    }

    public static void main(String[] args) {

        String producto = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
        String precio = JOptionPane.showInputDialog("Ingrese el precio del producto:");
        String descuento = JOptionPane.showInputDialog("Ingrese el descuento a aplicar : 10 , 20 , 50 ...%");

        double precioVal = Double.parseDouble(precio);
        double descuentoVal = Double.parseDouble(descuento);

        double calcular = calcular(precioVal, descuentoVal);

        String mensaje = "Resultados:\n"
                + "Precio original: " + precio + "\n"
                + "Descuento aplicado: " + descuento + "%\n"
                + "Precio con descuento: " + calcular;

        JOptionPane.showMessageDialog(null, mensaje);
    }
}