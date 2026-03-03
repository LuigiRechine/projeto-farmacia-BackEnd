package com.aprendendoValidation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendendoValidation.entities.Medicamento;
import com.aprendendoValidation.service.MedicamentoService;

@RestController
@RequestMapping ("/medicamento")
public class MedicamentoController {

	@Autowired
    private MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService produtoService) {
        this.medicamentoService = produtoService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> buscarMedicamentoId(@PathVariable Long id) {
        Medicamento medicamento = medicamentoService.buscarMedicamentosPorId(id);
        if (medicamento != null) {
            return ResponseEntity.ok(medicamento);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Medicamento>> buscarTodosMedicamento() {
        List<Medicamento> produtos = medicamentoService.buscarTodosMedicamentos();
        return ResponseEntity.ok(produtos);
    }

 
    @PostMapping("/")
    public ResponseEntity<Medicamento> salvaProduto(@RequestBody Medicamento medicamentos) {
        Medicamento saveMedicamentos = medicamentoService.salvarMedicamentos(medicamentos);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveMedicamentos);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> alteraProdutos(@PathVariable Long id, @RequestBody Medicamento medicamento) {
        Medicamento atualizaMedicamento = medicamentoService.atualizarMedicamento(id, medicamento);
        if (atualizaMedicamento != null) {
            return ResponseEntity.ok(atualizaMedicamento); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Medicamento> apagaMedicamento(@PathVariable Long id) {
        boolean apagaMedicamento = medicamentoService.apagarMedicamento(id);
        if (apagaMedicamento) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
