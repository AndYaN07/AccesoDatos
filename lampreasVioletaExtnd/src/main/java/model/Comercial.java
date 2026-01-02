package model;


/* Creamos model Comercial para la entrega evaluable del proyecto
* Las relaciones puedes ser:
*  - 1:N con Cliente (un comercial con muchos clientes)
*  - 1:N con Pedido (un comercial con muchos pedidos)
* */

import java.util.ArrayList;
import java.util.List;

public class Comercial {
    private Integer id;
    private String nombre;
    private String apellido;
    private String zona;

    // 1:N
    private List<Cliente> clientes = new ArrayList<>(); // Puede ser null si aun no hay cliente asignado

    // 1:N
    private List<Pedido> pedidos = new ArrayList<>();

    public Comercial() {}
    public Comercial(Integer id, String nombre, String apellido, String zona) {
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

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "Comercial{id=%d, nombre='%s', apellido='%s', zona='%s'}"
                .formatted(id, nombre, apellido, zona);
    }
}// class Comercial
