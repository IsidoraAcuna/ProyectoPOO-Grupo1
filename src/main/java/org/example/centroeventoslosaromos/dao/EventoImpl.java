package org.example.centroeventoslosaromos.dao;
import org.example.centroeventoslosaromos.database.ConexionBD;
import org.example.centroeventoslosaromos.model.Evento;
import org.example.centroeventoslosaromos.model.Matrimonio;
import org.example.centroeventoslosaromos.model.Cumpleanios;
import org.example.centroeventoslosaromos.model.Corporativo;

import java.util.ArrayList;
import java.util.List;

public class EventoImpl implements EventoDAO{
    private static final int TIPO_MATRIMONIO=1;
    private static final int TIPO_CUMPLEANIOS = 2;
    private static final int TIPO_CORPORATIVO =3;

    private static final String SQL_OBTENER_TODOS= "SELECT id,tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks,rut FROM EVENTO ORDER BY id;";
    private static final String SQL_INSERTAR="INSERT INTO EVENTO (tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks,rut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String SQL_EDITAR ="UPDATE eventp SET fecha = ?,cantidad_invitados = ?," +
            "horario = ?,estado = ?,ceremonia_en_lugar = ?,pisos_torta = ?,tematica = ?,horas_musica = ?," +
            "pasteleria,banda = ?,ministro = ?,equipo_audiovisual = ?,coffe_breaks = ? " +
            "WHERE id = ?;";

    @Override public List<Evento> obtenerTodos() throws PersistenciaException{
        return new ArrayList<>();
    }
    @Override public void insertar (Evento evento) throws PersistenciaException{

    }
    @Override public void editar(Evento evento) throws PersistenciaException{

    }
    @Override public void eliminar(int id) throws PersistenciaException{

    }
}
