package com.example.controller;

import com.example.service.GeneratedEntityService;
import com.example.model.GeneratedEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "Generated Entity Management")
@RestController
@RequestMapping("/api/generated-entities")
@Validated
public class GeneratedEntityController {

    private final GeneratedEntityService generatedEntityService;

    public GeneratedEntityController(GeneratedEntityService generatedEntityService) {
        this.generatedEntityService = generatedEntityService;
    }

    @ApiOperation(value = "Create a new Generated Entity")
    @PostMapping
    public ResponseEntity<GeneratedEntity> createGeneratedEntity(@Valid @RequestBody GeneratedEntity generatedEntity) {
        GeneratedEntity createdEntity = generatedEntityService.create(generatedEntity);
        return new ResponseEntity<>(createdEntity, HttpStatus.CREATED);
    }

    @ApiOperation(value = "Get a Generated Entity by ID")
    @GetMapping("/{id}")
    public ResponseEntity<GeneratedEntity> getGeneratedEntity(@PathVariable Long id) {
        GeneratedEntity entity = generatedEntityService.findById(id);
        return entity != null ? new ResponseEntity<>(entity, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @ApiOperation(value = "Update an existing Generated Entity")
    @PutMapping("/{id}")
    public ResponseEntity<GeneratedEntity> updateGeneratedEntity(@PathVariable Long id, @Valid @RequestBody GeneratedEntity generatedEntity) {
        GeneratedEntity updatedEntity = generatedEntityService.update(id, generatedEntity);
        return updatedEntity != null ? new ResponseEntity<>(updatedEntity, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @ApiOperation(value = "Delete a Generated Entity by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGeneratedEntity(@PathVariable Long id) {
        boolean isDeleted = generatedEntityService.delete(id);
        return isDeleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @ApiOperation(value = "Get all Generated Entities")
    @GetMapping
    public ResponseEntity<List<GeneratedEntity>> getAllGeneratedEntities() {
        List<GeneratedEntity> entities = generatedEntityService.findAll();
        return new ResponseEntity<>(entities, HttpStatus.OK);
    }
}