package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import model.Producto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import service.ProductosService;

@RestController
public class ProductosController {
    @Autowired
    ProductosService productosService;

    @GetMapping(value="/productos")
    public ResponseEntity<Flux<Producto>> productos() {
        return new ResponseEntity<>(productosService.catalogo(), HttpStatus.OK);
    }

    @GetMapping(value="/productos/por-categoria")
    public ResponseEntity<Flux<Producto>> productosCategoria(@RequestParam("categoria") String categoria) {
        return new ResponseEntity<>(productosService.productosCategoria(categoria), HttpStatus.OK);
    }

     @GetMapping(value="productos/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Mono<Producto>> productoCodigo(@PathVariable("codigo") int codigo){
        return  new ResponseEntity<>(productosService.productoCodigo(codigo), HttpStatus.OK);
    }

    @PostMapping(value="alta", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Mono<Void>> altaProducto(@RequestBody Producto producto){
        return new ResponseEntity<>(productosService.altaProducto(producto), HttpStatus.OK);
    }

    @DeleteMapping(value="productos/{codigo}")
    public Mono<ResponseEntity<Producto>> eliminaProducto(@PathVariable("codigo") int codigo){
        return productosService.eliminaProducto(codigo)
        .map(p-> new ResponseEntity<>(p, HttpStatus.OK))
        .switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
    }

    @PutMapping(value="productos/{codigo}")
    public Mono<ResponseEntity<Producto>> actuaProducto(@PathVariable("codigo") int codigo, @RequestParam("precio") double precio){
        return productosService.actualizaPrecio(codigo, precio)
        .map(p-> new ResponseEntity<>(p, HttpStatus.OK))
        .switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
    }


    
}
