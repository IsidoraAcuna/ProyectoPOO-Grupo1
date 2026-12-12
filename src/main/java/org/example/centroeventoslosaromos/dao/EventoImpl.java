package org.example.centroeventoslosaromos.dao;
import com.mysql.cj.protocol.a.SqlDateValueEncoder;
import org.example.centroeventoslosaromos.database.ConexionBD;
import org.example.centroeventoslosaromos.model.Evento;
import org.example.centroeventoslosaromos.model.Matrimonio;
import org.example.centroeventoslosaromos.model.Cumpleanios;
import org.example.centroeventoslosaromos.model.Corporativo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EventoImpl implements EventoDAO{
    private static final int TIPO_MATRIMONIO=1;
    private static final int TIPO_CUMPLEANIOS = 2;
    private static final int TIPO_CORPORATIVO =3;

    private static final String SQL_OBTENER_TODOS= "SELECT tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,rut_cliente,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks FROM EVENTO ORDER BY id;";
    private static final String SQL_INSERTAR="INSERT INTO EVENTO (tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,rut_cliente,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
    private static final String SQL_EDITAR ="UPDATE eventp SET fecha = ?,cantidad_invitados = ?," +
            "horario = ?,estado = ?,rut_cliente = ?,ceremonia_en_lugar = ?,pisos_torta = ?,tematica = ?,horas_musica = ?," +
            "pasteleria,banda = ?,ministro = ?,equipo_audiovisual = ?,coffe_breaks = ? " +
            "WHERE id = ?;";
    private static final String SQL_ELIMINAR =
            "DELETE FROM evento WHERE id = ?";

    @Override public List<Evento> obtenerTodos() throws PersistenciaException{
        List<Evento> eventos = new ArrayList<>();
        try (Connection con=ConexionBD.getConnection();
             PreparedStatement ps=con.prepareStatement(SQL_OBTENER_TODOS);
             ResultSet rs=ps.executeQuery()){
            while (rs.next()){
                eventos.add(crearDesdeFila(rs));
            } return eventos;
        }catch (SQLException e){
            throw new PersistenciaException("No fue posibkle obtener los eventos." +
                    "Verifique la conexion con la base de datos.");
        }
    }
    @Override public void insertar (Evento evento) throws PersistenciaException{

    }
    @Override public void editar(Evento evento) throws PersistenciaException{

    }
    @Override public void eliminar(int id) throws PersistenciaException{

    }
    private Evento crearDesdeFila(ResultSet rs) throws SQLException {
        int tipoEvento = rs.getInt("tipo_evento");
        String codigo = rs.getString("codigo");
        LocalDate fecha = rs.getDate("fecha").toLocalDate();
        int cantidadInvitados = rs.getInt("cantidad_invitados");
        String horario = rs.getString("horario");
        String estado = rs.getString("estado");
        String rutCliente=rs.getString("rut_cliente");
        Evento evento;
        if (tipoEvento == TIPO_MATRIMONIO) {
            evento = new Matrimonio(codigo,fecha,cantidadInvitados,horario,estado,rutCliente,
                    rs.getBoolean("ceremonia_en_lugar"),
                    rs.getInt("pisos_torta"),
                    rs.getBoolean("pasteleria"),
                    rs.getBoolean("banda"),
                    rs.getBoolean("ministro"));
        }else if (tipoEvento==TIPO_CUMPLEANIOS){
            evento =new Cumpleanios(codigo,fecha,cantidadInvitados,horario,estado,rutCliente,
                    rs.getString("tematica"),
                    rs.getInt("horas_musica"),
                    rs.getBoolean("pasteleria"),
                    rs.getBoolean("banda"),
                    rs.getBoolean("ministro"));
        }else if (tipoEvento==TIPO_CORPORATIVO){
            evento =new Corporativo(codigo,fecha,cantidadInvitados,horario,estado,rutCliente,
                    rs.getString("equipo_audiovisual"),
                    rs.getInt("coffe_breaks"));
        }else {
            throw new SQLException("Tipo de evento desconocido: "+tipoEvento);
        }
        evento.setId(codigo);
        return evento;
    }
    //codigo,fecha,cantidad_invitados,horario,estado,ceremonia_en_lugar,pisos_torta," +
    //tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual,
}
