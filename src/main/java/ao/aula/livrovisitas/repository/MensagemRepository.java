package ao.aula.livrovisitas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ao.aula.livrovisitas.model.Mensagem;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
    List<Mensagem> findAllByOrderByDataDesc();
}
