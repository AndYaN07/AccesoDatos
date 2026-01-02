package dao;

/*
* DAO para repartidor,
* Tomando referencia de
* ComercialDAO
*/

import db.Db;
import model.Repartidor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RepartidorDAO {

    // ----------------------------------------------------------
    // SENTENCIAS SQL PREPARADAS COMO CONSTANTES
    // ----------------------------------------------------------

    private static final String INSERT_SQL =
            "INSERT INTO repartidor (id, nombre, apellido, zona) VALUES (?, ?, ?, ?)";
    // Consulta SQL para insertar un repartidor.

    private static final String SELECT_BY_ID_SQL =
            "SELECT id, nombre, apellido, zona FROM repartidor WHERE id = ?";
    // Consulta SQL para buscar un repartidor por su ID.

    private static final String SELECT_ALL_SQL =
            "SELECT id, nombre, apellido, zona FROM repartidor ORDER BY id";
    // Consulta SQL para obtener todos los repartidores ordenados por id.

    private static final String UPDATE_SQL =
            "UPDATE repartidor SET nombre = ?, apellido = ?, zona = ? WHERE id = ?";
    // Consulta SQL para poder actualizar un repartidor con el ID especifico

    private static final String DELETE_SQL =
            "DELETE FROM repartidor WHERE id = ?";
    // Consulta SQL para eliminar un repartidor segun su ID



    private static final String SEARCH_SQL = """
                    SELECT id, nombre, apellido, zona
                    FROM repartidor
                    WHERE CAST(id AS TEXT) ILIKE ? 
                        OR nombre ILIKE ?  
                        OR apellido ILIKE ?
                    ORDER BY id                    
                    """;


    // ----------------------------------------------------------
    // MÉTODO: INSERTAR UN Repartidor
    // ----------------------------------------------------------

    public void insert(Repartidor r) throws SQLException {
        // Método público que inserta un repartidor en la base de datos.
        // Recibe un objeto repartidor y lanza SQLException si algo sale mal.

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, r.getId());              // Parámetro 1 → columna id
            ps.setString(2, r.getNombre());      // Parámetro 2 → columna nombre
            ps.setString(3, r.getApellido());   // Parámetro 3 → columna apellido
            ps.setString(4, r.getZona());      //Parámetro 4 -> columna zona

            ps.executeUpdate();
            // Ejecuta la sentencia. Como es un INSERT, no devuelve ResultSet.

            // Recuperar el ID generado por PostgreSQL
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);
                    r.setId(idGenerado);  // lo guardamos en el objeto
                }
            }

        }
    }

    // Versión transaccional: usa una conexión que le pasa el servicio
    public void insert(Repartidor r, Connection con) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, r.getId());            // Parámetro 1 → columna id
            ps.setString(2, r.getNombre());     // Parámetro 2 → columna nombre
            ps.setString(3, r.getApellido());   // Parámetro 3 → columna apellido
            ps.setString(4, r.getZona());       //Parámetro 4 -> columna zona

            ps.executeUpdate();
        }
    }

    // ----------------------------------------------------------
    // MÉTODO: BUSCAR Repartidor POR ID
    // ----------------------------------------------------------

    public Repartidor findById(int id) throws SQLException {
        // Devuelve el Repartidor cuyo id coincida con el parámetro.
        // Si no existe, devuelve null.

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);  // Asignamos el id al parámetro ?

            try (ResultSet rs = ps.executeQuery()) {
                // executeQuery() devuelve un ResultSet ↔ una tabla virtual con las filas devueltas.

                if (rs.next()) {
                    // Si rs.next() = true → hay fila. Avanzamos a ella y leemos sus columnas.

                    return new Repartidor(
                            rs.getInt("id"),          // Columna 'id'
                            rs.getString("nombre"),   // Columna 'nombre'
                            rs.getString("apellido"),     // Columna 'apellido'
                            rs.getString("zona")          //Columna 'zona'
                    );
                }

                return null;
                // Si no hay resultado, devolvemos null para indicar "no encontrado".
            }
        }
    }


    // ----------------------------------------------------------
    // MÉTODO: LISTAR TODOS LOS Repartidores
    // ----------------------------------------------------------

    public List<Repartidor> findAll() throws SQLException {
        // Devuelve una lista con todos los Repartidores de la tabla.
        // Nunca devuelve null; si no hay datos, devuelve lista vacía.

        List<Repartidor> out = new ArrayList<>();

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // Iteramos por cada fila del ResultSet.
                // Cada fila se convierte en un objeto Repartidor.

                Repartidor r = new Repartidor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("zona")
                );

                out.add(r);   // Añadimos el Repartidor a la lista.
            }
        }

        return out;   // Devolvemos la lista completa.
    }

    public List<Repartidor> search(String filtro) throws SQLException {

        String patron = "%" + filtro + "%";

        try (Connection con = Db.getConnection();
             PreparedStatement pst = con.prepareStatement(SEARCH_SQL)) {
            pst.setString(1, patron);
            pst.setString(2, patron);
            pst.setString(3, patron);

            List<Repartidor> out = new ArrayList<>();

            try(ResultSet rs = pst.executeQuery()){

                while (rs.next()){
                    out.add(mapRow(rs));
                }
            }
            return out;
        }
    }

    private Repartidor mapRow(ResultSet rs) throws SQLException {

        Repartidor r = new Repartidor(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("zona")
        );

        return r;
    }

    // ----------------------------------------------------------
    // MÉTODO: EDITAR Repartidor (UPDATE)
    // ----------------------------------------------------------

    public boolean update(Repartidor r) throws SQLException {

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, r.getNombre());
            ps.setString(2, r.getApellido());
            ps.setString(3, r.getZona());
            ps.setInt(4, r.getId());

            return ps.executeUpdate() == 1;
        }
    }


    // ----------------------------------------------------------
    // MÉTODO: ELIMINAR Repartidor (DELETE)
    // ----------------------------------------------------------

    public boolean delete(int id) throws SQLException {

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }

} // class RepartidorDAO
