package teste.registro.teste.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import teste.registro.teste.model.Teste;
import teste.registro.teste.repo.ITesteRepo;

@Service
public class TesteServImp implements ITesteServ{

    @Autowired
    private ITesteRepo repo;

    @Override
    public Teste adicionar(Teste teste) {
        String nome=teste.getNome();
        teste.setNome(nome);
        return repo.save(teste);
    }
}
