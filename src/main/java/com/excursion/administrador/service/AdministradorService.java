package com.excursion.administrador.service;

import com.excursion.administrador.model.Administrador;
import com.excursion.administrador.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdministradorService {

    @Autowired
    private AdministradorRepository repo;

    public List<Administrador> listar() {
        return repo.findAll();
    }

    public Administrador obtener(Long id) {
        return repo.findById(id);
    }

    public Administrador guardar(Administrador a) {
        return repo.save(a);
    }

    public Administrador actualizar(Administrador a) {
        return repo.update(a);
    }

    public boolean eliminar(Long id) {
        return repo.delete(id);
    }
}