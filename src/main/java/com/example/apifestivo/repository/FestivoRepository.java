package com.example.apifestivo.repository;

import com.example.apifestivo.domain.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FestivoRepository extends JpaRepository<Festivo, Integer> {
    List<Festivo> findByPaisId(Integer idPais);
}
