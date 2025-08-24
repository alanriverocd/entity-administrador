package com.excursion.administrador.repository;

import com.excursion.administrador.model.Administrador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdministradorRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Administrador> findAll() {
        return jdbc.query("SELECT * FROM TBL_ADMINISTRADOR", (rs, rowNum) -> {
            Administrador a = new Administrador();
            a.setIdAdministrador(rs.getLong("ID_ADMIN"));
            a.setNombre(rs.getString("NOMBRE_ADMIN"));
            a.setEmail(rs.getString("EMAIL"));
            a.setContrasena(rs.getString("CONTRASENA"));
            return a;
        });
    }

    public Administrador findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_ADMINISTRADOR WHERE ID_ADMIN = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Administrador a = new Administrador();
                a.setIdAdministrador(rs.getLong("ID_ADMIN"));
                a.setNombre(rs.getString("NOMBRE_ADMIN"));
                a.setEmail(rs.getString("EMAIL"));
                a.setContrasena(rs.getString("CONTRASENA"));
                return a;
            });
    }

    public Administrador save(Administrador a) {
        jdbc.update("INSERT INTO TBL_ADMINISTRADOR (NOMBRE_ADMIN, EMAIL, CONTRASENA) VALUES (?, ?, ?)",
                a.getNombre(), a.getEmail(), a.getContrasena());
        // Obtener el último ID insertado (asumiendo autoincrement)
        Long id = jdbc.queryForObject("SELECT MAX(ID_ADMIN) FROM TBL_ADMINISTRADOR", Long.class);
        return findById(id);
    }

    public Administrador update(Administrador a) {
        int rows = jdbc.update("UPDATE TBL_ADMINISTRADOR SET NOMBRE_ADMIN = ?, EMAIL = ?, CONTRASENA = ? WHERE ID_ADMIN = ?",
                a.getNombre(), a.getEmail(), a.getContrasena(), a.getIdAdministrador());
        return rows > 0 ? findById(a.getIdAdministrador()) : null;
    }

    public boolean delete(Long id) {
        int rows = jdbc.update("DELETE FROM TBL_ADMINISTRADOR WHERE ID_ADMIN = ?", id);
        return rows > 0;
    }
}