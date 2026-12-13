package org.example.centroeventoslosaromos.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.centroeventoslosaromos.database.ConexionBD;
import java.sql.*;

import java.time.LocalDate;

public class VistaVisualizacionController {
    @FXML private TableView<String[]> tblEventos;
    @FXML private TableColumn<String[], String> colCodigo, colTipo, colCliente, colFecha, colEstado;
    @FXML private TableColumn<String[],Double> colCosto;
    @FXML private Button btnAgregar,btnEditar,btnEliminar,btnSi,btnNo;
    @FXML private TextField txtBuscador;
    @FXML private Label lblMensaje;
    @FXML private Pane paneConfirmacion;

    @FXML
    private void initialize() {
        columna(colCodigo, 1);
        columna(colTipo, 2);
        columna(colCliente, 3);
        columna(colFecha, 4);
        columna(colEstado, 5);
        txtBuscador.clear();
        txtBuscador.textProperty().addListener((o, antes, ahora) -> cargarEventos());
        lblMensaje.setText("");
        paneConfirmacion.getParent().setVisible(false);
        cargarEventos();
    }

    private void columna(TableColumn<String[], String> col, int i) {
        col.setCellValueFactory(c -> new SimpleStringProperty(c.getValue()[i]));
    }

    private void cargarEventos() {
        String sql = "SELECT e.id, e.codigo, e.tipo_evento, e.rut, e.fecha, e.estado "
                + "FROM EVENTO e JOIN CLIENTE c ON c.rut = e.rut "
                + "WHERE CONCAT_WS(' ', e.id, e.codigo, e.rut, c.nombre_o_razon_social) LIKE ?";
        String[] tipos = {"Corporativo", "Cumpleaños", "Matrimonio"};
        tblEventos.getItems().clear();
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + txtBuscador.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tblEventos.getItems().add(new String[]{rs.getString(1), rs.getString(2),
                        tipos[rs.getInt(3) - 1], rs.getString(4), rs.getString(5), rs.getString(6)});
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void agregarEvento() {
        abrirFormulario(null);
    }

    @FXML
    private void editarEvento() {
        String[] fila = tblEventos.getSelectionModel().getSelectedItem();
        if (fila == null) lblMensaje.setText("Selecciona un evento.");
        else abrirFormulario(fila[0]);
    }

    private void abrirFormulario(String id) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/org/example/centroeventoslosaromos/formulario-view.fxml"));
            Parent root = loader.load();
            if (id != null) {
                FormularioEventoController formulario = loader.getController();
                formulario.cargarEvento(id);
            }
            ((Stage) tblEventos.getScene().getWindow()).setScene(new Scene(root));
        } catch (Exception e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void pedirConfirmacionDeEliminacion() {
        boolean haySeleccion = tblEventos.getSelectionModel().getSelectedItem() != null;
        paneConfirmacion.getParent().setVisible(haySeleccion);
        lblMensaje.setText(haySeleccion ? "" : "Selecciona un evento.");
    }

    @FXML
    private void eliminarEvento() {
        String[] fila = tblEventos.getSelectionModel().getSelectedItem();
        if (fila == null) return;
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM EVENTO WHERE id = ?")) {
            ps.setString(1, fila[0]);
            ps.executeUpdate();
            cargarEventos();
            lblMensaje.setText("Evento eliminado.");
        } catch (SQLException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
        paneConfirmacion.getParent().setVisible(false);
    }

    @FXML
    private void abortarEliminacion() {
        paneConfirmacion.getParent().setVisible(false);
    }
}
