package com.portafolio.optimizer.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ItemDto {
    @NotBlank(message = "nombre es requerido")
    private String nombre;

    @Min(value = 0, message = "peso debe ser >= 0")
    private int peso;

    @Min(value = 0, message = "ganancia debe ser >= 0")
    private int ganancia;

    public ItemDto() {}
    public ItemDto(String nombre, int peso, int ganancia) {
        this.nombre = nombre; this.peso = peso; this.ganancia = ganancia;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getPeso() { return peso; }
    public void setPeso(int peso) { this.peso = peso; }
    public int getGanancia() { return ganancia; }
    public void setGanancia(int ganancia) { this.ganancia = ganancia; }
}
