package com.example.apifestivo.repository;

import com.example.apifestivo.domain.TipoFestivo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoFestivoRepository extends JpaRepository<TipoFestivo, Integer> {
}
