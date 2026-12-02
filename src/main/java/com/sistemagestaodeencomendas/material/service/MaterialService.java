package com.sistemagestaodeencomendas.material.service;

import com.sistemagestaodeencomendas.material.dto.MaterialRequestDTO;
import com.sistemagestaodeencomendas.material.dto.MaterialResponseDTO;
import com.sistemagestaodeencomendas.material.dto.MovimentacaoEstoqueDTO;
import com.sistemagestaodeencomendas.material.entity.Material;
import com.sistemagestaodeencomendas.material.mapper.MaterialMapper;
import com.sistemagestaodeencomendas.material.repository.MaterialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final MaterialMapper materialMapper;

    public MaterialService(
            MaterialRepository materialRepository,
            MaterialMapper materialMapper
    ) {
        this.materialRepository = materialRepository;
        this.materialMapper = materialMapper;
    }

    @Transactional
    public MaterialResponseDTO cadastrar(MaterialRequestDTO dto) {
        Material material = new Material(
                dto.nome(),
                dto.unidadeMedida(),
                dto.custoUnitario()
        );

        return materialMapper.toResponseDTO(
                materialRepository.save(material)
        );
    }

    @Transactional(readOnly = true)
    public List<MaterialResponseDTO> listarTodos() {
        return materialRepository.findAll()
                .stream()
                .map(materialMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public MaterialResponseDTO buscarPorId(Long id) {
        Material material = buscarEntidade(id);
        return materialMapper.toResponseDTO(material);
    }

    @Transactional
    public MaterialResponseDTO registrarEntrada(
            Long id,
            MovimentacaoEstoqueDTO dto
    ) {
        Material material = buscarEntidade(id);
        material.registrarEntrada(dto.quantidade());

        return materialMapper.toResponseDTO(
                materialRepository.save(material)
        );
    }

    @Transactional
    public MaterialResponseDTO registrarSaida(
            Long id,
            MovimentacaoEstoqueDTO dto
    ) {
        Material material = buscarEntidade(id);
        material.registrarSaida(dto.quantidade());

        return materialMapper.toResponseDTO(
                materialRepository.save(material)
        );
    }

    private Material buscarEntidade(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Material não encontrado com ID: " + id
                ));
    }
}