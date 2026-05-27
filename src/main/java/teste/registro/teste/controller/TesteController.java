package teste.registro.teste.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
    public ResponseEntity<Teste> addTeste(@RequestBody Teste teste) {

        return ResponseEntity.status(201).body(serv.adicionar(teste));


    }


    @GetMapping("/trazerteste")
    public ArrayList<Teste> retorno() {
        return (ArrayList<Teste>) dao.findAll();
    }

    @GetMapping("/trazerteste/{numero}")
    public ResponseEntity<Teste> retornoNumero(@PathVariable("numero") Integer numero) {
        Teste result = dao.findById(numero).orElse(null);
        if (result == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(result);
        }


    }
}