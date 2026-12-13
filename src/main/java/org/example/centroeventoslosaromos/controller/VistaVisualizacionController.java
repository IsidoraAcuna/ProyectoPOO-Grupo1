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

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class VistaVisualizacionController {
    private final EventoDAO dao = new EventoImpl();

    @FXML private TextField txtBuscador;
    @FXML private Button btnAgregar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private Pane paneConfirmacion;
    @FXML private Button btnSi;
    @FXML private Button btnNo;
    @FXML private Label lblMensaje;
    @FXML private TableView tblEventos;
    @FXML private TableColumn <Evento,String> colCodigo;
    @FXML private TableColumn <Evento,String> colTipo;
    @FXML private TableColumn <Evento,String> colCliente;
    @FXML private TableColumn <Evento, LocalDate> colFecha;
    @FXML private TableColumn <Evento,String> colEstado;
    @FXML private TableColumn <Evento,Double> colCosto;


    @FXML
    private void agregarEvento() {}
    @FXML
    private void editarEvento(){}
    @FXML
    private void pedirConfirmacionDeEliminacion(){}
    @FXML
    private void eliminarEvento(){}
    @FXML
    private void abortarEliminacion(){}

}
