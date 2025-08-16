package com.portafolio.optimizer.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class OptimizeInput {
    @Min(value = 0, message = "capacidad debe ser >= 0")
    private int capacidad;

    @NotEmpty(message = "objetos no debe estar vacío")
    @Valid
    private List<ItemDto> objetos;

    public OptimizeInput() {}
    public OptimizeInput(int capacidad, List<ItemDto> objetos) {
        this.capacidad = capacidad; this.objetos = objetos;
    }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public List<ItemDto> getObjetos() { return objetos; }
    public void setObjetos(List<ItemDto> objetos) { this.objetos = objetos; }
}
