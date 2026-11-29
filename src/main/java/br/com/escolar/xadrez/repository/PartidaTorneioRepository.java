package br.com.escolar.xadrez.repository;

import br.com.escolar.xadrez.entity.PartidaTorneio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaTorneioRepository extends JpaRepository<PartidaTorneio, Long> {
}