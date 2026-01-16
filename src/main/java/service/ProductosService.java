package service;


import model.Producto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductosService {
    Flux<Producto> catalogo();
    Flux<Producto> productosCategoria(String categoria);
    Mono<Producto> productoCodigo(int codigo);
    Mono<Void> altaProducto(Producto producto);
    Mono<Producto> eliminaProducto(int codigo);
    Mono<Producto> actualizaPrecio(int codigo, double precio);
}
