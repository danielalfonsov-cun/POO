import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        String Pin = "1234";  // PIN
        int intentos = 0;
        boolean aprobado = false;

        while (intentos < 3 && !aprobado){
            String input = JOptionPane.showInputDialog("Ingrese su PIN:");

            if (input == null) {//null
                JOptionPane.showMessageDialog(null, "Operación cancelada");
                return; //Salida
            }

            if (!input.matches("\\d+")) { // valida caracteres
                JOptionPane.showMessageDialog(null, "Error: el PIN solo puede contener números");
                continue;//
            }
            intentos++;

            if (input.equals(Pin)) {
                JOptionPane.showMessageDialog(null, "Transacción aprobada");
                aprobado = true;
            } else {
                if (intentos < 3) {
                    JOptionPane.showMessageDialog(null, "PIN incorrecto Intento " + intentos + " de 3 ");
                }
              }//else
        }//while
        if (!aprobado) {
            JOptionPane.showMessageDialog(null, "Tarjeta bloqueada");
        }
    }//main
}