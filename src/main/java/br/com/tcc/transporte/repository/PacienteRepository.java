package br.com.tcc.transporte.repository;

import br.com.tcc.transporte.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
