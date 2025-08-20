package com.ejemplo.literalura.repository;

import com.ejemplo.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Lista autores vivos en un año determinado
    List<Autor> findByAñoNacimientoLessThanEqualAndAñoFallecimientoGreaterThanEqual(int añoInicio, int añoFin);
}