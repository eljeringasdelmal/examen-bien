package org.example.examen2bredes;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen2bredes.controller.EmpleadoController;

public class MainController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtTipo; // TextField en lugar de ComboBox
    @FXML private TextField txtSalario;
    @FXML private TextField txtAntiguedad;
    @FXML private TextField txtHoras;
    @FXML private TextField txtPagoHora;
    @FXML private TextField txtVentas;
    @FXML private Label lblResultado;

    private EmpleadoController controller = new EmpleadoController();

    @FXML
    public void initialize() {
        // Sin ComboBox, no se necesita inicialización especial
    }

    @FXML
    public void calcular() {
        try {
            double resultado = controller.procesar(
                    txtTipo.getText(),
                    txtNombre.getText(),
                    Double.parseDouble(txtSalario.getText()),
                    Integer.parseInt(txtAntiguedad.getText()),
                    txtHoras.getText().isEmpty() ? 0 : Integer.parseInt(txtHoras.getText()),
                    txtPagoHora.getText().isEmpty() ? 0 : Double.parseDouble(txtPagoHora.getText()),
                    txtVentas.getText().isEmpty() ? 0 : Double.parseDouble(txtVentas.getText())
            );

            lblResultado.setText("Salario: " + resultado);

        } catch (Exception e) {
            lblResultado.setText("Error: " + e.getMessage());
        }
    }
}