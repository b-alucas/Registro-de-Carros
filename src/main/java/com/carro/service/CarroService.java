package com.carro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.carro.model.Carro;
import com.carro.repository.CarroRepository;

@Service
public class CarroService {
    
    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository){
        this.carroRepository = carroRepository;
    }

    public Carro criarCarro(Carro carro){
        return carroRepository.save(carro);
    }

    public List<Carro> listarCarros(){
        return carroRepository.findAll();
    }

    public Carro editarCarro(Carro carro, Long id){
        carro.setId(id);
        return carroRepository.save(carro);
    }

    public String deletarCarro(Long id){
        if(carroRepository.existsById(id)){
            carroRepository.deleteById(id);
            return "Carro removido com sucesso";
        }
        return "Carro com id "+ id +" não encontrado";
    }
}
