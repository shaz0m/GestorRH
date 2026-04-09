/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataModel;
import java.util.Objects;

/**
 *
 * @author wende
 */
public class Veiculo {

    private String modelo;
    private String marca;
    private Integer placa;

    public Veiculo(Integer placa, String modelo, String morada) {
        this.modelo = modelo;
        this.marca = marca;
        this.placa = placa;
    }

    public Integer getPlaca() {
        return placa;
    }

    public void setPlaca(Integer placa) {
        this.placa = placa;
    }

    public String modelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + Objects.hashCode(this.placa);
        hash = 17 * hash + Objects.hashCode(this.modelo);
        hash = 17 * hash + Objects.hashCode(this.marca);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Veiculo other = (Veiculo) obj;
        if (!Objects.equals(this.modelo, this.modelo)) {
            return false;
        }
        if (!Objects.equals(this.marca, this.marca)) {
            return false;
        }
        return Objects.equals(this.placa, other.placa);
    }

    @Override
    public String toString() {
        StringBuilder sd = new StringBuilder();
        sd.append("Veiculo{");
        sd.append("placa=").append(placa);
        sd.append("marca=").append(modelo);
        sd.append("modelo").append(marca);
        sd.append("}");
        return sd.substring(0);
    }
}
