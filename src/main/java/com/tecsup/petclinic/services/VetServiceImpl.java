package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import com.tecsup.petclinic.mappers.VetMapper;
import com.tecsup.petclinic.repositories.VetRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class VetServiceImpl implements VetService {

    private final VetRepository vetRepository;
    private final VetMapper vetMapper;

    public VetServiceImpl(VetRepository vetRepository, VetMapper vetMapper) {
        this.vetRepository = vetRepository;
        this.vetMapper = vetMapper;
    }

    @Override
    public VetDTO create(VetDTO vetDTO) {
        Vet vet = vetMapper.mapToEntity(vetDTO);
        Vet savedVet = vetRepository.save(vet);
        log.info("Veterinario creado: {}", savedVet);
        return vetMapper.mapToDto(savedVet);
    }

    @Override
    public VetDTO update(VetDTO vetDTO) {
        // Verificar que el veterinario existe antes de actualizar
        if (vetDTO.getId() == null) {
            throw new IllegalArgumentException("ID cannot be null for update");
        }
        findById(vetDTO.getId()); // Esto lanzará excepción si no existe

        Vet vet = vetMapper.mapToEntity(vetDTO);
        Vet updatedVet = vetRepository.save(vet);
        log.info("Veterinario actualizado: {}", updatedVet);
        return vetMapper.mapToDto(updatedVet);
    }

    @Override
    public void delete(Integer id) throws VetNotFoundException {
        VetDTO vet = findById(id);
        vetRepository.deleteById(id); // Mejor usar deleteById
        log.info("Veterinario eliminado con ID: {}", id);
    }

    @Override
    public VetDTO findById(Integer id) throws VetNotFoundException {
        Optional<Vet> vetOpt = vetRepository.findById(id);
        if (vetOpt.isEmpty()) {
            throw new VetNotFoundException("Veterinario con ID " + id + " no encontrado.");
        }
        return vetMapper.mapToDto(vetOpt.get());
    }

    @Override
    public List<VetDTO> findByFirstName(String firstName) {
        List<Vet> vets = vetRepository.findByFirstName(firstName);
        log.info("Encontrados {} veterinarios con nombre: {}", vets.size(), firstName);
        return vets.stream()
                .map(vetMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VetDTO> findByLastName(String lastName) {
        List<Vet> vets = vetRepository.findByLastName(lastName);
        log.info("Encontrados {} veterinarios con apellido: {}", vets.size(), lastName);
        return vets.stream()
                .map(vetMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VetDTO> findByEmail(String email) {
        List<Vet> vets = vetRepository.findByEmail(email);
        log.info("Encontrados {} veterinarios con email: {}", vets.size(), email);
        return vets.stream()
                .map(vetMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VetDTO> findByPhone(String phone) {
        List<Vet> vets = vetRepository.findByPhone(phone);
        log.info("Encontrados {} veterinarios con teléfono: {}", vets.size(), phone);
        return vets.stream()
                .map(vetMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VetDTO> findAll() {
        List<Vet> vets = vetRepository.findAll();
        log.info("Encontrados {} veterinarios en total", vets.size());
        return vets.stream()
                .map(vetMapper::mapToDto)
                .collect(Collectors.toList());
    }
}