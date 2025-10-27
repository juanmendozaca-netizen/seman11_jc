package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import com.tecsup.petclinic.mappers.VetMapper;
import com.tecsup.petclinic.repositories.VetRepository;
import com.tecsup.petclinic.util.TObjectCreate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class VetServiceMockitoTest {

    @Mock
    private VetRepository repository;

    @Mock
    private VetMapper vetMapper;

    @InjectMocks
    private VetServiceImpl vetService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test findById()
     */
    @Test
    public void testFindVetById() throws VetNotFoundException {

        Vet vetExpected = TObjectCreate.getVet();
        VetDTO vetDTOExpected = new VetDTO(vetExpected.getId(), vetExpected.getFirstName(),
                vetExpected.getLastName(), vetExpected.getEmail(),
                vetExpected.getPhone(), vetExpected.getActive());

        when(repository.findById(1)).thenReturn(Optional.of(vetExpected));
        when(vetMapper.mapToDto(vetExpected)).thenReturn(vetDTOExpected);

        VetDTO vet = vetService.findById(1);

        assertEquals(vetExpected.getFirstName(), vet.getFirstName());
    }

    /**
     * Test findByFirstName()
     */
    @Test
    public void testFindVetByFirstName() {

        String FIND_NAME = "James";
        List<Vet> vetsExpected = TObjectCreate.getVetsForFindByFirstName();

        when(repository.findByFirstName(FIND_NAME)).thenReturn(vetsExpected);
        when(vetMapper.mapToDto(any(Vet.class))).thenAnswer(i -> {
            Vet v = i.getArgument(0);
            return new VetDTO(v.getId(), v.getFirstName(), v.getLastName(), v.getEmail(), v.getPhone(), v.getActive());
        });

        List<VetDTO> vets = vetService.findByFirstName(FIND_NAME);
        assertEquals(vetsExpected.size(), vets.size());
    }

    /**
     * Test findByLastName() - CORREGIDO
     */
    @Test
    public void testFindVetByLastName() {

        String LAST_NAME = "Ortega";
        List<Vet> vetsExpected = TObjectCreate.getVetsForFindByLastName();

        when(repository.findByLastName(LAST_NAME)).thenReturn(vetsExpected);
        when(vetMapper.mapToDto(any(Vet.class))).thenAnswer(i -> {
            Vet v = i.getArgument(0);
            return new VetDTO(v.getId(), v.getFirstName(), v.getLastName(), v.getEmail(), v.getPhone(), v.getActive());
        });

        List<VetDTO> vets = vetService.findByLastName(LAST_NAME); // Ahora retorna List<VetDTO>
        assertEquals(vetsExpected.size(), vets.size());
    }

    /**
     * Test findByEmail() - CORREGIDO
     */
    @Test
    public void testFindVetByEmail() {

        String EMAIL = "linda.douglas@petclinic.com";
        List<Vet> vetsExpected = TObjectCreate.getVetsForFindByEmail();

        when(repository.findByEmail(EMAIL)).thenReturn(vetsExpected);
        when(vetMapper.mapToDto(any(Vet.class))).thenAnswer(i -> {
            Vet v = i.getArgument(0);
            return new VetDTO(v.getId(), v.getFirstName(), v.getLastName(), v.getEmail(), v.getPhone(), v.getActive());
        });

        List<VetDTO> vets = vetService.findByEmail(EMAIL); // Ahora retorna List<VetDTO>
        assertEquals(vetsExpected.size(), vets.size());
    }

    /**
     * Test create()
     */
    @Test
    public void testCreateVet() {

        Vet newVet = TObjectCreate.newVet();
        Vet newVetCreated = TObjectCreate.newVetCreated();

        VetDTO newVetDTO = new VetDTO(null, newVet.getFirstName(), newVet.getLastName(),
                newVet.getEmail(), newVet.getPhone(), newVet.getActive());
        VetDTO expectedDTO = new VetDTO(7, newVet.getFirstName(), newVet.getLastName(),
                newVet.getEmail(), newVet.getPhone(), newVet.getActive());

        when(vetMapper.mapToEntity(newVetDTO)).thenReturn(newVet);
        when(repository.save(newVet)).thenReturn(newVetCreated);
        when(vetMapper.mapToDto(newVetCreated)).thenReturn(expectedDTO);

        VetDTO createdVet = vetService.create(newVetDTO);

        assertNotNull(createdVet.getId());
        assertEquals(expectedDTO.getFirstName(), createdVet.getFirstName());
        assertEquals(expectedDTO.getLastName(), createdVet.getLastName());
        assertEquals(expectedDTO.getEmail(), createdVet.getEmail());
    }

    /**
     * Test update() - CORREGIDO
     */
    @Test
    public void testUpdateVet() throws VetNotFoundException {

        Vet vetForUpdate = TObjectCreate.newVetCreatedForUpdate();
        VetDTO vetDTOForUpdate = new VetDTO(vetForUpdate.getId(), vetForUpdate.getFirstName(),
                vetForUpdate.getLastName(), vetForUpdate.getEmail(), vetForUpdate.getPhone(), vetForUpdate.getActive());

        // Mock para verificar que el veterinario existe
        when(repository.findById(vetForUpdate.getId())).thenReturn(Optional.of(vetForUpdate));
        when(vetMapper.mapToEntity(vetDTOForUpdate)).thenReturn(vetForUpdate);
        when(repository.save(vetForUpdate)).thenReturn(vetForUpdate);
        when(vetMapper.mapToDto(vetForUpdate)).thenReturn(vetDTOForUpdate);

        VetDTO updatedVet = vetService.update(vetDTOForUpdate);

        assertEquals(vetDTOForUpdate.getFirstName(), updatedVet.getFirstName());
        assertEquals(vetDTOForUpdate.getPhone(), updatedVet.getPhone());
    }

    /**
     * Test delete() - CORREGIDO
     */
    @Test
    public void testDeleteVet() throws VetNotFoundException {

        Vet vetToDelete = TObjectCreate.newVetCreatedForDelete();
        VetDTO vetDTO = new VetDTO(vetToDelete.getId(), vetToDelete.getFirstName(),
                vetToDelete.getLastName(), vetToDelete.getEmail(),
                vetToDelete.getPhone(), vetToDelete.getActive());

        when(repository.findById(vetToDelete.getId())).thenReturn(Optional.of(vetToDelete));
        when(vetMapper.mapToDto(vetToDelete)).thenReturn(vetDTO);
        doNothing().when(repository).deleteById(vetToDelete.getId()); // Cambiado a deleteById

        vetService.delete(vetToDelete.getId());

        verify(repository, times(1)).deleteById(vetToDelete.getId()); // Verificar deleteById
    }

    /**
     * Test adicional para findByPhone()
     */
    @Test
    public void testFindVetByPhone() {

        String PHONE = "6085551234";
        List<Vet> vetsExpected = TObjectCreate.getVetsForFindByPhone();

        when(repository.findByPhone(PHONE)).thenReturn(vetsExpected);
        when(vetMapper.mapToDto(any(Vet.class))).thenAnswer(i -> {
            Vet v = i.getArgument(0);
            return new VetDTO(v.getId(), v.getFirstName(), v.getLastName(), v.getEmail(), v.getPhone(), v.getActive());
        });

        List<VetDTO> vets = vetService.findByPhone(PHONE);
        assertEquals(vetsExpected.size(), vets.size());
    }

    /**
     * Test adicional para findAll()
     */
    @Test
    public void testFindAllVets() {

        List<Vet> vetsExpected = TObjectCreate.getAllVets();

        when(repository.findAll()).thenReturn(vetsExpected);
        when(vetMapper.mapToDto(any(Vet.class))).thenAnswer(i -> {
            Vet v = i.getArgument(0);
            return new VetDTO(v.getId(), v.getFirstName(), v.getLastName(), v.getEmail(), v.getPhone(), v.getActive());
        });

        List<VetDTO> vets = vetService.findAll();
        assertEquals(vetsExpected.size(), vets.size());
    }
}