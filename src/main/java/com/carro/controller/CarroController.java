package com.carro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carro.model.Carro;
import com.carro.service.CarroService;

@RestController
@RequestMapping("/carro")
public class CarroController {
    
    private final CarroService carroService;

    public CarroController(CarroService carroService){
        this.carroService = carroService;
    }

    @PostMapping("/criarCarro")
    public Carro criarCarro(@RequestBody Carro carro){
        return carroService.criarCarro(carro);
    }

    @GetMapping("/listarCarros")
    public List<Carro> listarCarros(){
        return carroService.listarCarros();
    }

    @PutMapping("/editarCarro/{id}")
    public ResponseEntity<?> editarCarro(@RequestBody Carro car, @PathVariable Long id){
        Carro carro = carroService.editarCarro(car, id);
        return ResponseEntity.ok(carro);
    }

    @DeleteMapping("/deletarCarro/{id}")
    public ResponseEntity<?> deletarCarro(@PathVariable Long id){
        String mensagem = carroService.deletarCarro(id);
        return ResponseEntity.ok(mensagem);
    }

}
