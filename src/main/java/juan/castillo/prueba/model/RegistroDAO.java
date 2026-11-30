package juan.castillo.prueba.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RegistroDAO {

    public Map<String, Integer> obtenerCategoriasActivas() throws SQLException {
        Map<String, Integer> categorias = new LinkedHashMap<>();
        String sql = "SELECT id_categoria, nombre_categoria FROM categorias WHERE activo = 1 ORDER BY nombre_categoria";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categorias.put(rs.getString("nombre_categoria"), rs.getInt("id_categoria"));
            }
        }
        return categorias;
    }

    public List<Registro> listarActivos() throws SQLException {
        List<Registro> lista = new ArrayList<>();
        String sql = "SELECT r.id_registro, r.id_categoria, c.nombre_categoria, r.documento_codigo, " +
                "r.nombre_completo, r.correo_contacto, r.tipo_seleccion, r.destacado, r.activo " +
                "FROM registros_principales r " +
                "INNER JOIN categorias c ON r.id_categoria = c.id_categoria " +
                "WHERE r.activo = 1 " +
                "ORDER BY r.id_registro DESC";

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Registro(
                        rs.getInt("id_registro"),
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria"),
                        rs.getString("documento_codigo"),
                        rs.getString("nombre_completo"),
                        rs.getString("correo_contacto"),
                        rs.getString("tipo_seleccion"),
                        rs.getInt("destacado") == 1,
                        rs.getInt("activo") == 1
                ));
            }
        }
        return lista;
    }

    public boolean insertar(Registro reg) throws SQLException {
        String sql = "INSERT INTO registros_principales " +
                "(id_categoria, documento_codigo, nombre_completo, correo_contacto, tipo_seleccion, destacado, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?, 1)";

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, reg.getIdCategoria());
            ps.setString(2, reg.getDocumentoCodigo().trim());
            ps.setString(3, reg.getNombreCompleto().trim());
            ps.setString(4, reg.getCorreoContacto() == null ? null : reg.getCorreoContacto().trim());
            ps.setString(5, reg.getTipoSeleccion());
            ps.setInt(6, reg.isDestacado() ? 1 : 0);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Registro reg) throws SQLException {
        String sql = "UPDATE registros_principales SET " +
                "id_categoria = ?, documento_codigo = ?, nombre_completo = ?, " +
                "correo_contacto = ?, tipo_seleccion = ?, destacado = ? " +
                "WHERE id_registro = ? AND activo = 1";

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, reg.getIdCategoria());
            ps.setString(2, reg.getDocumentoCodigo().trim());
            ps.setString(3, reg.getNombreCompleto().trim());
            ps.setString(4, reg.getCorreoContacto() == null ? null : reg.getCorreoContacto().trim());
            ps.setString(5, reg.getTipoSeleccion());
            ps.setInt(6, reg.isDestacado() ? 1 : 0);
            ps.setInt(7, reg.getIdRegistro());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarLogico(int idRegistro) throws SQLException {
        String sql = "UPDATE registros_principales SET activo = 0 WHERE id_registro = ?";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idRegistro);
            return ps.executeUpdate() > 0;
        }
    }
}

