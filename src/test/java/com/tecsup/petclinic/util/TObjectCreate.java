package com.tecsup.petclinic.util;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;

import java.util.ArrayList;
import java.util.List;

public class TObjectCreate {


    public static Vet getVet() {
        return new Vet(1, "James", "Carter", "james.carter@petclinic.com", "6085551234", true);
    }

    public static Vet newVet() {
        return new Vet(null, "Carlos", "Perez", "carlos.perez@petclinic.com", "6085559999", true);
    }

    public static Vet newVetCreated() {
        Vet vet = newVet();
        vet.setId(7);
        return vet;
    }

    public static VetDTO newVetDTO() {
        VetDTO newDTO = new VetDTO();
        newDTO.setFirstName("Carlos");
        newDTO.setLastName("Perez");
        newDTO.setEmail("carlos.perez@petclinic.com");
        newDTO.setPhone("6085559999");
        newDTO.setActive(true);
        return newDTO;
    }

    public static VetDTO newVetDTOCreated() {
        VetDTO vetDTO = newVetDTO();
        vetDTO.setId(7);
        return vetDTO;
    }

    public static Vet newVetForUpdate() {
        return new Vet(2, "Helen", "Leary", "helen.leary@petclinic.com", "6085552345", true);
    }

    public static Vet newVetCreatedForUpdate() {
        Vet vet = newVetForUpdate();
        vet.setFirstName("Helena");
        vet.setPhone("6085550000");
        return vet;
    }

    public static Vet newVetCreatedForDelete() {
        return new Vet(6, "Sharon", "Jenkins", "sharon.jenkins@petclinic.com", "6085556789", false);
    }

    public static List<Vet> getVetsForFindByFirstName() {
        List<Vet> vets = new ArrayList<>();
        vets.add(new Vet(1, "James", "Carter", "james.carter@petclinic.com", "6085551234", true));
        vets.add(new Vet(3, "James", "Smith", "james.smith@petclinic.com", "6085558888", true));
        return vets;
    }

    public static List<Vet> getVetsForFindByLastName() {
        List<Vet> vets = new ArrayList<>();
        vets.add(new Vet(4, "Rafael", "Ortega", "rafael.ortega@petclinic.com", "6085554567", true));
        vets.add(new Vet(5, "Henry", "Stevens", "henry.stevens@petclinic.com", "6085555678", true));
        return vets;
    }

    public static List<Vet> getVetsForFindByEmail() {
        List<Vet> vets = new ArrayList<>();
        vets.add(new Vet(3, "Linda", "Douglas", "linda.douglas@petclinic.com", "6085553456", true));
        return vets;
    }

    public static List<Vet> getVetsForFindByPhone() {
        List<Vet> vets = new ArrayList<>();
        vets.add(new Vet(2, "Helen", "Leary", "helen.leary@petclinic.com", "6085552345", true));
        return vets;
    }

    public static List<Vet> getAllVets() {
        List<Vet> vets = new ArrayList<>();
        vets.add(new Vet(1, "James", "Carter", "james.carter@petclinic.com", "6085551234", true));
        vets.add(new Vet(2, "Helen", "Leary", "helen.leary@petclinic.com", "6085552345", true));
        vets.add(new Vet(3, "Linda", "Douglas", "linda.douglas@petclinic.com", "6085553456", true));
        vets.add(new Vet(4, "Rafael", "Ortega", "rafael.ortega@petclinic.com", "6085554567", true));
        vets.add(new Vet(5, "Henry", "Stevens", "henry.stevens@petclinic.com", "6085555678", true));
        vets.add(new Vet(6, "Sharon", "Jenkins", "sharon.jenkins@petclinic.com", "6085556789", false));
        return vets;
    }
}
