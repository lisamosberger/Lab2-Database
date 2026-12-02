package com.example.delC_JPA;

import jakarta.persistence.*;

@Entity
@Table(name = "pet", schema = "vetclinic")
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id", nullable = false)
    private Integer id;

    @Column(name = "pet_name", nullable = false, length = 50)
    private String petName;

    @ManyToOne
    @JoinColumn(name = "species_id")
    private Species species;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    @Override
    public String toString() {
        return String.format("Pet | ID: %-3d | name: %-8s | species: %s",
                id, petName, species);
    }
}