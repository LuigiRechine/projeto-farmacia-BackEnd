package com.aprendendoValidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aprendendoValidation.entities.Medicamento;
import com.aprendendoValidation.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	final private MedicamentoRepository medicamentoRepository;

	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
			this.medicamentoRepository = medicamentoRepository;
		}

	public List<Medicamento> buscarTodosMedicamentos() {
		return medicamentoRepository.findAll();
	}

	public Medicamento buscarMedicamentosPorId(Long id) {
		Optional<Medicamento> hospede = medicamentoRepository.findById(id);
		return hospede.orElse(null);
	}

	public Medicamento salvarMedicamentos(Medicamento atMedicamento) {
		return medicamentoRepository.save(atMedicamento);
	}

	public Medicamento atualizarMedicamento(Long id, Medicamento atMedicamento) {
		Optional<Medicamento> exeMedicamento = medicamentoRepository.findById(id);
		if (exeMedicamento.isPresent()) {
			atMedicamento.setId(id);
			return medicamentoRepository.save(atMedicamento);
		} else {
			return null;
		}
	}

	public Boolean apagarMedicamento(Long id) {
		Optional<Medicamento> exeMedicamento = medicamentoRepository.findById(id);
		if (exeMedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
