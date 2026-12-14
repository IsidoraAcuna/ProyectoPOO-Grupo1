package org.example.centroeventoslosaromos.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.centroeventoslosaromos.dao.EventoImpl;
import org.example.centroeventoslosaromos.dao.PersistenciaException;
import org.example.centroeventoslosaromos.database.ConexionBD;
import org.example.centroeventoslosaromos.model.Evento;
import java.sql.*;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class VistaVisualizacionController {
    @FXML private TableView<String[]> tblEventos;
    @FXML private TableColumn<String[], String> colCodigo, colTipo, colCliente, colFecha, colEstado;
    @FXML private TableColumn<String[],String> colCosto;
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
        columna(colCosto,6);
        txtBuscador.clear();
        txtBuscador.textProperty().addListener((o, antes, ahora) -> cargarEventos());
        lblMensaje.setText("");
        paneConfirmacion.setVisible(false);
        cargarEventos();
    }

    private void columna(TableColumn<String[], String> col, int i) {
        col.setCellValueFactory(c -> new SimpleStringProperty(c.getValue()[i]));
    }

    private void cargarEventos() {
        String sql = "SELECT e.id, e.codigo, e.tipo_evento, e.rut_cliente, e.fecha, e.estado "
                + "FROM EVENTO e JOIN CLIENTE c ON c.rut = e.rut_cliente "
                + "WHERE CONCAT_WS(' ', e.id, e.codigo, e.rut_cliente, c.nombre_o_razon_social) LIKE ?";
        String[] tipos = {"Corporativo", "Cumpleaños", "Matrimonio"};
        tblEventos.getItems().clear();
        Map<Integer, String> costos = calcularCostos();
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + txtBuscador.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tblEventos.getItems().add(new String[]{rs.getString(1), rs.getString(2),
                        tipos[rs.getInt(3) - 1], rs.getString(4), rs.getString(5), rs.getString(6),
                        costos.getOrDefault(rs.getInt(1), "—")});
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    // Cada subclase de Evento calcula su propio costo (polimorfismo)
    private Map<Integer, String> calcularCostos() {
        Map<Integer, String> costos = new HashMap<>();
        NumberFormat pesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));
        try {
            for (Evento evento : new EventoImpl().obtenerTodos()) {
                costos.put(evento.getId(), pesos.format(evento.calcularCostoTotal()));
            }
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
        return costos;
    }

    @FXML
    private void agregarEvento() {
        abrirFormulario(null);
    }

    @FXML
    private void editarEvento() {
        String[] fila = tblEventos.getSelectionModel().getSelectedItem();
        if (fila == null) lblMensaje.setText("Selecciona un evento.");
        else abrirFormulario(fila[1]); // fila[1] es el codigo
    }

    private void abrirFormulario(String codigo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/org/example/centroeventoslosaromos/formulario-view.fxml"));
            Parent root = loader.load();
            if (codigo != null) {
                FormularioEventoController formulario = loader.getController();
                formulario.cargarEvento(codigo);
            }
            ((Stage) tblEventos.getScene().getWindow()).setScene(new Scene(root));
        } catch (Exception e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void pedirConfirmacionDeEliminacion() {
        boolean haySeleccion = tblEventos.getSelectionModel().getSelectedItem() != null;
        paneConfirmacion.setVisible(haySeleccion);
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
        paneConfirmacion.setVisible(false);
    }

    @FXML
    private void abortarEliminacion() {
        paneConfirmacion.setVisible(false);
    }
}