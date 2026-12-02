package com.sistemagestaodeencomendas.consumomaterial.service;

import com.sistemagestaodeencomendas.consumomaterial.dto.ConsumoMaterialRequestDTO;
import com.sistemagestaodeencomendas.consumomaterial.dto.ConsumoMaterialResponseDTO;
import com.sistemagestaodeencomendas.consumomaterial.entity.ConsumoMaterial;
import com.sistemagestaodeencomendas.consumomaterial.mapper.ConsumoMaterialMapper;
import com.sistemagestaodeencomendas.consumomaterial.repository.ConsumoMaterialRepository;
import com.sistemagestaodeencomendas.itempedido.entity.ItemPedido;
import com.sistemagestaodeencomendas.itempedido.repository.ItemPedidoRepository;
import com.sistemagestaodeencomendas.material.entity.Material;
import com.sistemagestaodeencomendas.material.repository.MaterialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ConsumoMaterialService {

    private final ConsumoMaterialRepository consumoRepository;
    private final ItemPedidoRepository itemPedidoRepository;
    private final MaterialRepository materialRepository;
    private final ConsumoMaterialMapper consumoMapper;

    public ConsumoMaterialService(
            ConsumoMaterialRepository consumoRepository,
            ItemPedidoRepository itemPedidoRepository,
            MaterialRepository materialRepository,
            ConsumoMaterialMapper consumoMapper
    ) {
        this.consumoRepository = consumoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
        this.materialRepository = materialRepository;
        this.consumoMapper = consumoMapper;
    }

    @Transactional
    public ConsumoMaterialResponseDTO cadastrar(ConsumoMaterialRequestDTO dto) {

        ItemPedido itemPedido = itemPedidoRepository.findById(dto.itemPedidoId())
                .orElseThrow(() -> new RuntimeException(
                        "Item do pedido não encontrado."
                ));

        Material material = materialRepository.findById(dto.materialId())
                .orElseThrow(() -> new RuntimeException(
                        "Material não encontrado."
                ));

        ConsumoMaterial consumo = new ConsumoMaterial(
                itemPedido,
                material,
                dto.quantidadeNecessaria()
        );

        return consumoMapper.toResponseDTO(
                consumoRepository.save(consumo)
        );
    }

    @Transactional(readOnly = true)
    public List<ConsumoMaterialResponseDTO> listarTodos() {
        return consumoRepository.findAll()
                .stream()
                .map(consumoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ConsumoMaterialResponseDTO buscarPorId(Long id) {
        ConsumoMaterial consumo = consumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Consumo de material não encontrado."
                ));

        return consumoMapper.toResponseDTO(consumo);
    }
}