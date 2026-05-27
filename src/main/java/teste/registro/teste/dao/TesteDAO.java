package teste.registro.teste.dao;

import org.springframework.data.annotation.Id;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;
import teste.registro.teste.model.Teste;


public interface TesteDAO extends CrudRepository<Teste, Integer> {
}
