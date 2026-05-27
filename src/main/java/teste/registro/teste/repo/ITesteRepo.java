package teste.registro.teste.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import teste.registro.teste.model.Teste;


public interface ITesteRepo extends CrudRepository<Teste,String> {


}
