package org.example.centroeventoslosaromos.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import org.example.centroeventoslosaromos.dao.EventoDAO;
import org.example.centroeventoslosaromos.dao.EventoImpl;
import org.example.centroeventoslosaromos.dao.PersistenciaException;
import org.example.centroeventoslosaromos.model.Evento;
import org.example.centroeventoslosaromos.model.Matrimonio;
import org.example.centroeventoslosaromos.model.Cumpleanios;
import org.example.centroeventoslosaromos.model.Corporativo;

public class FormularioEventoController {
//    private final EventoDAO dao = new EventoImpl();
    @FXML private TextField txtCodigo;
    @FXML private TextField txtCliente;
    @FXML private TextField txtInvitados;
    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<String> cbHorario;
    @FXML private ComboBox<String> cbEstado;
    @FXML private DatePicker dpFecha;
    @FXML private TitledPane paneCoorporativo;
    @FXML private ComboBox<String> cbEquipoAudiovisual;
    @FXML private TextField txtCoffeBreaks;
    @FXML private TitledPane paneCumpleanios;
    @FXML private ComboBox<String> cbTematica;
    @FXML private TextField txtHorasMusica;
    @FXML private TitledPane paneMatrimonio;
    @FXML private CheckBox chkCeremonia;
    @FXML private TextField txtPisosTorta;
    @FXML private CheckBox chkMinistro;
    @FXML private CheckBox chkBanda;
    @FXML private CheckBox chkPasteleria;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;
    @FXML private Label lblMensajeFormulario;

    @FXML
    private void finalizarGuardar(){}

    @FXML
    private void cancelar(){}
}
