package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@Slf4j

public class VetServiceTest {

    @Autowired
    private VetService vetService;

    /**
     * Test findById()
     */
    @Test
    public void testFindVetById() {

        Integer ID = 1;
        String NAME_EXPECTED = "James";

        VetDTO vet = null;

        try {
            vet = this.vetService.findById(ID);
        } catch (VetNotFoundException e) {
            fail(e.getMessage());
        }

        assertEquals(NAME_EXPECTED, vet.getFirstName());
        log.info("Vet found: {}", vet);
    }

    /**
     * Test findByFirstName()
     */
    @Test
    public void testFindVetByFirstName() {

        String FIND_NAME = "James";
        int SIZE_EXPECTED = 1;

        List<VetDTO> vets = this.vetService.findByFirstName(FIND_NAME);

        assertEquals(SIZE_EXPECTED, vets.size());
        log.info("Vets found: {}", vets);
    }

    /**
     * Test findByLastName() - CORREGIDO
     */
    @Test
    public void testFindVetByLastName() {

        String LAST_NAME = "Leary";
        int SIZE_EXPECTED = 1;

        // CORRECCIÓN: Cambiado de List<Vet> a List<VetDTO>
        List<VetDTO> vets = this.vetService.findByLastName(LAST_NAME);

        assertEquals(SIZE_EXPECTED, vets.size());
        log.info("Vets found: {}", vets);
    }

    /**
     * Test findByEmail() - CORREGIDO
     */
    @Test
    public void testFindVetByEmail() {

        String EMAIL = "helen.leary@petclinic.com";
        int SIZE_EXPECTED = 1;

        // CORRECCIÓN: Cambiado de List<Vet> a List<VetDTO>
        List<VetDTO> vets = this.vetService.findByEmail(EMAIL);

        assertEquals(SIZE_EXPECTED, vets.size());
        log.info("Vets found: {}", vets);
    }

    /**
     * Test create()
     */
    @Test
    public void testCreateVet() {

        VetDTO vetDTO = new VetDTO();
        vetDTO.setFirstName("Carlos");
        vetDTO.setLastName("Perez");
        vetDTO.setEmail("carlos.perez@petclinic.com");
        vetDTO.setPhone("6085559999");
        vetDTO.setActive(true);

        VetDTO newVetDTO = this.vetService.create(vetDTO);

        log.info("Vet created: {}", newVetDTO);

        assertNotNull(newVetDTO.getId());
        assertEquals("Carlos", newVetDTO.getFirstName());
        assertEquals("Perez", newVetDTO.getLastName());
        assertEquals("carlos.perez@petclinic.com", newVetDTO.getEmail());
    }

    /**
     * Test update()
     */
    @Test
    public void testUpdateVet() {

        // Create a new vet first
        VetDTO vetDTO = new VetDTO();
        vetDTO.setFirstName("Miguel");
        vetDTO.setLastName("Lopez");
        vetDTO.setEmail("miguel.lopez@petclinic.com");
        vetDTO.setPhone("6085551111");
        vetDTO.setActive(true);

        VetDTO createdVet = this.vetService.create(vetDTO);

        // Update values
        createdVet.setFirstName("Miguelito");
        createdVet.setPhone("6085552222");

        VetDTO updatedVet = this.vetService.update(createdVet);

        log.info("Vet updated: {}", updatedVet);

        assertEquals("Miguelito", updatedVet.getFirstName());
        assertEquals("6085552222", updatedVet.getPhone());
    }

    /**
     * Test delete()
     */
    @Test
    public void testDeleteVet() {

        // Create new vet to delete
        VetDTO vetDTO = new VetDTO();
        vetDTO.setFirstName("Pedro");
        vetDTO.setLastName("Sanchez");
        vetDTO.setEmail("pedro.sanchez@petclinic.com");
        vetDTO.setPhone("6085553333");
        vetDTO.setActive(true);

        VetDTO createdVet = this.vetService.create(vetDTO);
        log.info("Vet created for delete: {}", createdVet);

        try {
            this.vetService.delete(createdVet.getId());
        } catch (VetNotFoundException e) {
            fail(e.getMessage());
        }

        // Verify deletion
        try {
            this.vetService.findById(createdVet.getId());
            fail("Vet should not exist after deletion");
        } catch (VetNotFoundException e) {
            assertTrue(true);
        }
    }

    /**
     * Test adicional para findByPhone()
     */
    @Test
    public void testFindVetByPhone() {

        String PHONE = "6085551234";
        int SIZE_EXPECTED = 1;

        List<VetDTO> vets = this.vetService.findByPhone(PHONE);

        assertEquals(SIZE_EXPECTED, vets.size());
        log.info("Vets found by phone: {}", vets);
    }

    /**
     * Test adicional para findAll()
     */
    @Test
    public void testFindAllVets() {

        List<VetDTO> vets = this.vetService.findAll();

        assertFalse(vets.isEmpty());
        log.info("All vets found: {}", vets.size());
    }
}