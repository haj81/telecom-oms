package com.example.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotNull;

/**
 * Represents the generated entity mapped to the 'generatedentity' table.
 */
@Entity
public class GeneratedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Gets the ID of the generated entity.
     *
     * @return the ID of the generated entity
     */
    @NotNull
    public Long getId() {
        return id;
    }

    /**
     * Sets the ID of the generated entity.
     *
     * @param id the ID to set
     */
    public void setId(Long id) {
        this.id = id;
    }
}