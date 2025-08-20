package com.ejemplo.literalura.service;

import com.ejemplo.literalura.model.Autor;
import com.ejemplo.literalura.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public Autor registrarAutor(Autor autor) {
        return autorRepository.save(autor);
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosEn(int año) {
        return autorRepository.findByAñoNacimientoLessThanEqualAndAñoFallecimientoGreaterThanEqual(año, año);
    }
}