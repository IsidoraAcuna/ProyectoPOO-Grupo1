package org.example.centroeventoslosaromos.controller;

//import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.centroeventoslosaromos.database.ConexionBD;
import java.sql.*;

public class FormularioEventoController {
    @FXML private ComboBox<String> cmbClienteExistente, cmbTipoEvento, cmbHorario, cmbEstado, cmbEquipoAudiovisual, cmbTematica;
    @FXML private TextField txtRut, txtNombreCliente, txtTelefono, txtIdEvento,
            txtInvitados, txtCoffeeBreaks, txtHorasMusica, txtPisosTorta;
    @FXML private DatePicker dpFecha;
    @FXML private TitledPane paneCorporativo, paneCumpleanios, paneMatrimonio;
    @FXML private CheckBox chkCeremonia, chkMinistro, chkBanda, chkPasteleria;
    @FXML private Button btnGuardar, btnCancelar;

    @FXML
    private void initialize() {
        // El texto de ejemplo pasa a ser texto de ayuda
        for (TextField t : new TextField[]{txtRut, txtNombreCliente, txtTelefono,
                txtInvitados, txtCoffeeBreaks, txtHorasMusica, txtPisosTorta}) {
            t.setPromptText(t.getText());
            t.clear();
        }
        cmbTipoEvento.getItems().addAll("corporativo", "cumpleaños", "matrimonio");
        cmbHorario.getItems().addAll("almuerzo", "cena");
        cmbEstado.getItems().addAll("cotizado", "reservado", "pagado", "realizado");
        cmbEquipoAudiovisual.getItems().addAll("basico", "completo");
        cmbTematica.getItems().addAll("clasico", "tematico", "sorpresa");

        cmbTipoEvento.getSelectionModel().selectedIndexProperty().addListener((o, antes, ahora) -> activarPaneles());
        activarPaneles();
        cmbClienteExistente.setOnAction(e -> cargarCliente());
        btnGuardar.setOnAction(e -> guardar());
        btnCancelar.setOnAction(e -> volver());

        try (Connection con = ConexionBD.getConnection(); Statement st = con.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT rut FROM CLIENTE");
            while (rs.next()) cmbClienteExistente.getItems().add(rs.getString(1));
        } catch (SQLException e) {
            avisar("Error: " + e.getMessage());
        }
    }

    private int tipo() {
        return cmbTipoEvento.getSelectionModel().getSelectedIndex() + 1;
    }

    private void activarPaneles () {
        paneCorporativo.setDisable(tipo() != 1);
        paneCumpleanios.setDisable(tipo() != 2);
        paneMatrimonio.setDisable(tipo() != 3);
    }

    private void cargarCliente() {
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM CLIENTE WHERE rut = ?;")) {
            ps.setString(1, cmbClienteExistente.getValue());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtRut.setText(rs.getString("rut"));
                txtNombreCliente.setText(rs.getString("nombre_o_razon_social"));
                txtTelefono.setText(rs.getString("telefono"));
            }
        } catch (SQLException e) {
            avisar("Error: " + e.getMessage());
        }
    }

    public void cargarEvento(String codigo) {
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM EVENTO WHERE codigo = ?")) {
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return;
            txtIdEvento.setText(codigo);
            cmbClienteExistente.setValue(rs.getString("rut_cliente"));
            cargarCliente();
            cmbTipoEvento.getSelectionModel().select(rs.getInt("tipo_evento") - 1);
            dpFecha.setValue(rs.getDate("fecha").toLocalDate());
            txtInvitados.setText(rs.getString("cantidad_invitados"));
            cmbHorario.setValue(rs.getString("horario"));
            cmbEstado.setValue(rs.getString("estado"));
            cmbEquipoAudiovisual.setValue(rs.getString("equipo_audiovisual"));
            txtCoffeeBreaks.setText(rs.getString("coffe_breaks"));
            cmbTematica.setValue(rs.getString("tematica"));

            txtHorasMusica.setText(rs.getString("horas_musica"));
            txtPisosTorta.setText(rs.getString("pisos_torta"));
            chkCeremonia.setSelected(rs.getBoolean("ceremonia_en_lugar"));
            chkMinistro.setSelected(rs.getBoolean("ministro"));
            chkBanda.setSelected(rs.getBoolean("banda"));
            chkPasteleria.setSelected(rs.getBoolean("pasteleria"));
        } catch (SQLException e) {
            avisar("Error: " + e.getMessage());
        }
    }

    private void guardar() {
        int tipo = tipo();
        if (tipo == 0 || txtRut.getText().isBlank() || txtNombreCliente.getText().isBlank()
                || txtTelefono.getText().isBlank() || dpFecha.getValue() == null
                || cmbHorario.getValue() == null || cmbEstado.getValue() == null
                || tipo == 1 && cmbEquipoAudiovisual.getValue() == null
                || tipo == 2 && cmbTematica.getValue() == null) {
            avisar("Faltan datos o el tipo de evento no es válido.");
            return;
        }
        String columnas = "tipo_evento, fecha, cantidad_invitados, horario, estado, rut_cliente, "
                + "ceremonia_en_lugar, pisos_torta, tematica, horas_musica, pasteleria, banda, "
                + "ministro, equipo_audiovisual, coffe_breaks";
        try (Connection con = ConexionBD.getConnection()) {
            Object[] datos = {
                    tipo, Date.valueOf(dpFecha.getValue()), numero(txtInvitados),
                    cmbHorario.getValue(), cmbEstado.getValue(), txtRut.getText().trim(),
                    tipo == 3 && chkCeremonia.isSelected(),
                    tipo == 3 ? numero(txtPisosTorta) : null,
                    tipo == 2 ? cmbTematica.getValue() : null,
                    tipo == 2 ? numero(txtHorasMusica) : null,
                    chkPasteleria.isSelected(), chkBanda.isSelected(), chkMinistro.isSelected(),
                    tipo == 1 ? cmbEquipoAudiovisual.getValue() : null,
                    tipo == 1 ? numero(txtCoffeeBreaks) : null
            };
            ejecutar(con, "INSERT INTO CLIENTE VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE "
                            + "rut = VALUES(rut), nombre_o_razon_social = VALUES(nombre_o_razon_social), telefono = VALUES(telefono)",
                    txtRut.getText().trim(), txtNombreCliente.getText().trim(), txtTelefono.getText().trim());

            if (txtIdEvento.getText().isEmpty()) {
                String codigo = "EV" + System.currentTimeMillis() % 100000000;
                ejecutar(con, "INSERT INTO EVENTO (" + columnas + ", codigo) VALUES ("
                        + "?, ".repeat(datos.length) + "'" + codigo + "')", datos);
            } else {
                ejecutar(con, "UPDATE EVENTO SET " + columnas.replace(",", " = ?,")
                        + " = ? WHERE codigo = " + txtIdEvento.getText(), datos);
            }
            volver();
        } catch (Exception e) {
            avisar("Revisa los datos: " + e.getMessage());
        }
    }

    private int numero(TextField campo) {
        return Integer.parseInt(campo.getText().trim());
    }

    private void ejecutar(Connection con, String sql, Object... valores) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < valores.length; i++) ps.setObject(i + 1, valores[i]);
            ps.executeUpdate();
        }
    }

    private void volver() {
        try {
            Stage stage = (Stage) btnCancelar.getScene().getWindow();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource(
                    "/org/example/centroeventoslosaromos/visualizacion-view.fxml"))));
        } catch (Exception e) {
            avisar("Error: " + e.getMessage());
        }
    }

    private void avisar(String mensaje) {
        new Alert(Alert.AlertType.WARNING, mensaje).showAndWait();
    }
}
