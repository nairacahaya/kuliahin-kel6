package com.kuliahin.kel6.repository;

import com.kuliahin.kel6.model.PermohonanKontributor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PermohonanKontributorRepository extends JpaRepository<PermohonanKontributor, Long> {
    List<PermohonanKontributor> findByStatus(String status);
    boolean existsByMahasiswaIdAndStatus(int mahasiswaId, String status);
}