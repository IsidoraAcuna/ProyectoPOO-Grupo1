package org.example.centroeventoslosaromos.dao;
import org.example.centroeventoslosaromos.model.Evento;
import java.util.List;
public interface EventoDAO {
    List<Evento> obtenerTodos() throws PersistenciaException;
    void insertar(Evento evento) throws PersistenciaException;
    void actualizar(Evento evento) throws PersistenciaException;
    void eliminar(int id_evento) throws PersistenciaException;
}
