package teste.registro.teste.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import teste.registro.teste.dao.TesteDAO;
import teste.registro.teste.model.Teste;
import teste.registro.teste.repo.ITesteRepo;
import teste.registro.teste.service.ITesteServ;

import java.util.ArrayList;

@RestController
public class TesteController {

    @Autowired
    private TesteDAO dao;

    @Autowired
    private ITesteServ serv;

    @PostMapping("/criarteste")
    public ResponseEntity<Teste> addTeste (@RequestBody Teste teste){

              return ResponseEntity.status(201).body(serv.adicionar(teste));


    }

    @GetMapping("/trazerteste")
    public ArrayList<Teste> retorno(){
        return (ArrayList<Teste>) dao.findAll();
    }

}
