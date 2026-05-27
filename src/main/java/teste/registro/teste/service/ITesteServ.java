package teste.registro.teste.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import teste.registro.teste.model.Teste;

@Service
public interface ITesteServ {


    public Teste adicionar(Teste teste);
}
