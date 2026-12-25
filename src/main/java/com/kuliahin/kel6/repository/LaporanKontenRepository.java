package com.kuliahin.kel6.repository;

import com.kuliahin.kel6.model.LaporanKonten;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LaporanKontenRepository
        extends JpaRepository<LaporanKonten, Long> {

    List<LaporanKonten> findByStatus(String status);

    boolean existsByPelaporIdAndKontenIdAndStatus(
            int pelaporId,
            Long kontenId,
            String status
    );
}