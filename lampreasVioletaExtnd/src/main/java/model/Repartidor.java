package model;

/*
* Creando modelo REPARTIDOR para entrega evaluable del POLLecto.
* Las relaciones pueden ser:
* 1:N con pedidos. Un repartidor -> muchos pedidos
*/

import java.util.ArrayList;
import java.util.List;

public class Repartidor {
    private Integer id;
    private String nombre;
    private String apellido;
    private String zona;

    // 1:N
    private List<Pedido> pedidos = new ArrayList<>();


    public Repartidor() {}
    public Repartidor(Integer id, String nombre, String apellido, String zona) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.zona = zona;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "Repartidor{id=%d, nombre='%s', apellido='%s', zona='%s'}"
                .formatted(id, nombre, apellido, zona);
    }
} // calss Repartidor
