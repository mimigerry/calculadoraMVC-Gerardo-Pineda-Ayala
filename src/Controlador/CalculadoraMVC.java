package Controlador;

import Vista.CalculadoraVista;
import javax.swing.JOptionPane;
import modelo.Modelo;

public class CalculadoraMVC {

    private Modelo modelo;
    private CalculadoraVista vista;

    public CalculadoraMVC(Modelo modelo, CalculadoraVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        iniciarEventos();
    }

 
   private void iniciarEventos() {
        vista.btnSumar.addActionListener(e -> operar("+"));
        vista.btnRestar.addActionListener(e -> operar("-"));
        vista.btnMultiplicar.addActionListener(e -> operar("*"));
        vista.btnDividir.addActionListener(e -> operar("/"));
        vista.btnLimpiar.addActionListener(e -> limpiar());
    }

    private void operar(String operador) {
        try {
            double n1 = Double.parseDouble(vista.txtNum1.getText());
            double n2 = Double.parseDouble(vista.txtNum2.getText());
            double resultado = 0;

            switch (operador) {
                case "+":
                    resultado = modelo.sumar(n1, n2);
                    break;
                case "-":
                    resultado = modelo.restar(n1, n2);
                    break;
                case "*":
                    resultado = modelo.multiplicar(n1, n2);
                    break;
                case "/":
                    resultado = modelo.dividir(n1, n2);
                    break;
            }

            vista.txtResultado.setText(String.valueOf(resultado));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Por favor ingresa solo números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error matemático", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        vista.txtNum1.setText("");
        vista.txtNum2.setText("");
        vista.txtResultado.setText("");
        vista.txtNum1.requestFocus();
    }

    public static void main(String[] args) {
        Modelo modelo = new Modelo();
        CalculadoraVista vista = new CalculadoraVista();
        new CalculadoraMVC(modelo, vista);

        vista.setTitle("Calculadora Básica MVC");
        vista.setLocationRelativeTo(null); // Centra la ventana en pantalla
        vista.setVisible(true);
    }
}