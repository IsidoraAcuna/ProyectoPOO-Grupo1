package org.example.centroeventoslosaromos.dao;

import org.example.centroeventoslosaromos.database.ConexionBD;
import org.example.centroeventoslosaromos.model.Evento;
import org.example.centroeventoslosaromos.model.Matrimonio;
import org.example.centroeventoslosaromos.model.Cumpleanios;
import org.example.centroeventoslosaromos.model.Corporativo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EventoImpl implements EventoDAO{
    // Mismo orden que usa el formulario
    private static final int TIPO_CORPORATIVO = 1;
    private static final int TIPO_CUMPLEANIOS = 2;
    private static final int TIPO_MATRIMONIO = 3;

    private static final String SQL_OBTENER_TODOS= "SELECT id,tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,rut_cliente,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks FROM EVENTO ORDER BY id";
    private static final String SQL_INSERTAR="INSERT INTO EVENTO (tipo_evento,codigo," +
            "fecha,cantidad_invitados,horario,estado,rut_cliente,ceremonia_en_lugar,pisos_torta," +
            "tematica,horas_musica,pasteleria,banda,ministro,equipo_audiovisual," +
            "coffe_breaks) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_EDITAR ="UPDATE EVENTO SET codigo = ?,fecha = ?,cantidad_invitados = ?," +
            "horario = ?,estado = ?,rut_cliente = ?,ceremonia_en_lugar = ?,pisos_torta = ?,tematica = ?,horas_musica = ?," +
            "pasteleria = ?,banda = ?,ministro = ?,equipo_audiovisual = ?,coffe_breaks = ? " +
            "WHERE id = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM EVENTO WHERE id = ?";

    @Override
    public List<Evento> obtenerTodos() throws PersistenciaException{
        List<Evento> eventos = new ArrayList<>();
        try (Connection con=ConexionBD.getConnection();
             PreparedStatement ps=con.prepareStatement(SQL_OBTENER_TODOS);
             ResultSet rs=ps.executeQuery()){
            while (rs.next()){
                eventos.add(crearDesdeFila(rs));
            } return eventos;
        }catch (SQLException e){
            throw new PersistenciaException("No fue posible obtener los eventos." +
                    "Verifique la conexion con la base de datos.");
        }
    }
    @Override public void insertar (Evento evento) throws PersistenciaException{
        try (Connection con=ConexionBD.getConnection();
             PreparedStatement ps=con.prepareStatement(SQL_INSERTAR)){
            ps.setInt(1,idTipoDe(evento));
            asignarDatos(ps,evento,2);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("No fue posible registrar el evento "+
                    evento.getCodigo()+".",e);
        }
    }
    @Override public void editar(Evento evento) throws PersistenciaException{
        try (Connection con=ConexionBD.getConnection();
             PreparedStatement ps= con.prepareStatement(SQL_EDITAR)){
            asignarDatos(ps,evento,1);
            ps.setInt(16, evento.getId());
            if (ps.executeUpdate()==0){
                throw new PersistenciaException("No fue posible editar el evento: "+
                        "ya no existe en la base de datos.");
            }
        }catch (SQLException e){
            throw new PersistenciaException("No fue posible editar el evento "+
                    evento.getCodigo()+".",e);
        }
    }
    @Override public void eliminar(int id) throws PersistenciaException{
        try (Connection con=ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("No fue posible eliminar el evento. ",e);
        }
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
        evento.setId(rs.getInt("id"));
        return evento;
    }
    private void asignarDatos(PreparedStatement ps, Evento e, int i) throws SQLException {
        ps.setString(i, e.getCodigo());
        ps.setDate(i + 1, java.sql.Date.valueOf(e.getFecha()));
        ps.setInt(i + 2, e.getCantidadInvitados());
        ps.setString(i + 3, e.getHorario());
        ps.setString(i + 4, e.getEstado());
        ps.setString(i + 5, e.getRutCliente());

        // Valores por defecto para las columnas que no aplican a todos los tipos
        ps.setBoolean(i + 6, false);       // ceremonia_en_lugar
        ps.setNull(i + 7, Types.INTEGER);  // pisos_torta
        ps.setNull(i + 8, Types.VARCHAR);  // tematica
        ps.setNull(i + 9, Types.INTEGER);  // horas_musica
        ps.setBoolean(i + 10, false);      // pasteleria
        ps.setBoolean(i + 11, false);      // banda
        ps.setBoolean(i + 12, false);      // ministro
        ps.setNull(i + 13, Types.VARCHAR); // equipo_audiovisual
        ps.setNull(i + 14, Types.INTEGER); // coffe_breaks

        if (e instanceof Matrimonio matrimonio) {
            ps.setBoolean(i + 6, matrimonio.isCeremoniaEnLugar());
            ps.setInt(i + 7, matrimonio.getPisosTorta());
            ps.setBoolean(i + 10, matrimonio.isPasteleria());
            ps.setBoolean(i + 11, matrimonio.isBanda());
            ps.setBoolean(i + 12, matrimonio.isMinistro());
        } else if (e instanceof Cumpleanios cumpleanios) {
            ps.setString(i + 8, cumpleanios.getTematica());
            ps.setInt(i + 9, cumpleanios.getHorasMusica());
            ps.setBoolean(i + 10, cumpleanios.isPasteleria());
            ps.setBoolean(i + 11, cumpleanios.isBanda());
            ps.setBoolean(i + 12, cumpleanios.isMinistro());
        } else if (e instanceof Corporativo corporativo) {
            ps.setString(i + 13, corporativo.getEquipoAudiovisual());
            ps.setInt(i + 14, corporativo.getCoffeBreaks());
        }
    }
    private int idTipoDe(Evento evento) {
        return (evento instanceof Matrimonio) ? TIPO_MATRIMONIO
                : (evento instanceof Cumpleanios) ? TIPO_CUMPLEANIOS : TIPO_CORPORATIVO;
    }
}