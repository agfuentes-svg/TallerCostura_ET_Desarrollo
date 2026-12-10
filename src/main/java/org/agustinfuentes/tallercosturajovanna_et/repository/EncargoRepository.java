package org.agustinfuentes.tallercosturajovanna_et.repository;

import org.agustinfuentes.tallercosturajovanna_et.dao.EncargoDao;
import org.agustinfuentes.tallercosturajovanna_et.dao.MySqlArregloDao;
import org.agustinfuentes.tallercosturajovanna_et.dao.MySqlBordadoDao;
import org.agustinfuentes.tallercosturajovanna_et.dao.MySqlConfeccionMedidaDao;
import org.agustinfuentes.tallercosturajovanna_et.model.Arreglo;
import org.agustinfuentes.tallercosturajovanna_et.model.Bordado;
import org.agustinfuentes.tallercosturajovanna_et.model.ConfeccionMedida;
import org.agustinfuentes.tallercosturajovanna_et.model.Encargo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EncargoRepository {
    private final EncargoDao<Arreglo> arregloDao = new MySqlArregloDao();
    private final EncargoDao<Bordado> bordadoDao = new MySqlBordadoDao();
    private final EncargoDao<ConfeccionMedida> confeccionDao = new MySqlConfeccionMedidaDao();

    private final List<Encargo> encargos = new ArrayList<>();

    public void cargar() throws SQLException{
        encargos.clear();
        encargos.addAll(arregloDao.listar());
        encargos.addAll(bordadoDao.listar());
        encargos.addAll(confeccionDao.listar());
    }

    public List<Encargo> listar(){return encargos;}

    public void agregar(Encargo encargo) throws SQLException{
        if (encargo instanceof Arreglo a){
            arregloDao.insertar(a);
        } else if (encargo instanceof Bordado b) {
            bordadoDao.insertar(b);
        } else if (encargo instanceof ConfeccionMedida c) {
            confeccionDao.insertar(c);
        }
        encargos.add(encargo);
    }

    public void eliminar(Encargo encargo) throws SQLException{
        if (encargo instanceof Arreglo a){
            arregloDao.eliminar(a);
        } else if (encargo instanceof Bordado b) {
            bordadoDao.eliminar(b);
        } else if (encargo instanceof ConfeccionMedida c) {
            confeccionDao.eliminar(c);
        }
        encargos.remove(encargo);
    }

    public void actualizar(Encargo encargo, Encargo encargoNuevo) throws SQLException{
        if (encargo.getClass() != encargoNuevo.getClass()){
            throw new IllegalArgumentException("Tipo: no se puede cambiar el tipo del encargo.");
        }
        encargoNuevo.setId(encargo.getId());
        if (encargoNuevo instanceof Arreglo a){
            arregloDao.actualizar(a);
        } else if (encargoNuevo instanceof Bordado b) {
            bordadoDao.actualizar(b);
        } else if (encargoNuevo instanceof ConfeccionMedida c) {
            confeccionDao.actualizar(c);
        }
        encargos.set(encargos.indexOf(encargo), encargoNuevo);
    }
}
