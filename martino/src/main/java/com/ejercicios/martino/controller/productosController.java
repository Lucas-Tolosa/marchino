package com.ejercicios.martino.controller;

import com.ejercicios.martino.Service.ProductosService;
import com.ejercicios.martino.domain.Productos;
import com.ejercicios.martino.domain.itemCarrito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/Productos")
@CrossOrigin("*")
public class productosController {
    @Autowired
    private ProductosService ps;

    public productosController(){
    }
    //bueno aca deberiamos iterar creo para pasar por todos los datos
    @GetMapping("/todos")
    public Productos[] getProductos(){
        return ps.todosProductos();
    }

    @GetMapping("/producto/{nombre}")
    public Productos obtenerPorNombre(@PathVariable String nombre){
        Productos p = ps.encontrarPorNombre(nombre);
        System.out.println("obtenerPorNombre: "+nombre);
        System.out.println( p.toString());
        return p;
    }

    @PostMapping("/actualizar")
    public void actualizar (@RequestBody List<itemCarrito> carrito){
        for(itemCarrito it: carrito){
            for(Productos p: ps.todosProductos()){
                if(p.getId()==it.getId()){
                    if(it.getCantidad()<=p.getStock()){
                    ps.descontarStock(p.getNombre(),(p.getStock()-it.getCantidad()));
                    }
                    else {
                        throw new RuntimeException("te re fuiste pa");
                    }
                }
            }
        }
    }


}
