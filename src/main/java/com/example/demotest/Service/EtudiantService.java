package com.example.demotest.Service;


import com.example.demotest.Entity.Etudiant;
import com.example.demotest.Repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repo;

    public EtudiantService(EtudiantRepository repo) {
        this.repo = repo;
    }

    public List<Etudiant> getAll() {
        return repo.findAll();
    }

    public Etudiant getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Etudiant save(Etudiant e) {
        return repo.save(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
