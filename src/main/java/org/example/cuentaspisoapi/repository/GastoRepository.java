package org.example.cuentaspisoapi.repository;

import org.example.cuentaspisoapi.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GastoRepository extends JpaRepository<Gasto, Integer> {
}