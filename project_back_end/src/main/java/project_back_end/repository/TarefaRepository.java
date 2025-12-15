package project_back_end.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project_back_end.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
