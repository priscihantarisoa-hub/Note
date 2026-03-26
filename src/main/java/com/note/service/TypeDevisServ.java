package com.note.service;

import com.note.model.TypeDevis;
import com.note.repository.TypeDevisRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeDevisServ {
    
    private final TypeDevisRepo typeDevisRepo;
    
    public TypeDevisServ(TypeDevisRepo typeDevisRepo) {
        this.typeDevisRepo = typeDevisRepo;
    }
    
    public List<TypeDevis> findAll() {
        return typeDevisRepo.findAll();
    }
    
    public TypeDevis findById(Long id) {
        return typeDevisRepo.findById(id).orElse(null);
    }
    
    public TypeDevis save(TypeDevis typeDevis) {
        return typeDevisRepo.save(typeDevis);
    }
    
    public void delete(Long id) {
        typeDevisRepo.deleteById(id);
    }
}