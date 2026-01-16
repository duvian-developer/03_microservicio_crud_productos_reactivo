package service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import model.Producto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductosServiceImpl implements ProductosService {

    private static List<Producto> productos=new ArrayList<>(List.of(new Producto(100,"Azucar","Alimentación",1.10,20),
			new Producto(101,"Leche","Alimentación",1.20,15),
			new Producto(102,"Jabón","Limpieza",0.89,30),
			new Producto(103,"Mesa","Hogar",125,4),
			new Producto(104,"Televisión","Hogar",650,10),
			new Producto(105,"Huevos","Alimentación",2.20,30),
			new Producto(106,"Fregona","Limpieza",3.40,6),
			new Producto(107,"Detergente","Limpieza",8.7,12)));

    @Override
    public Flux<Producto> catalogo() {
       return Flux.fromIterable(productos).delayElements(Duration.ofSeconds(2));
    }

    @Override
    public Flux<Producto> productosCategoria(String categoria) {
        return catalogo()
        .filter(p->p.getCategoriaProducto().equals(categoria))
        .delayElements(Duration.ofSeconds(2));
    }

    @Override
    public Mono<Producto> productoCodigo(int codigo) {
       return catalogo()
       .filter(p->p.getCodigoProducto() ==codigo).next()
       .switchIfEmpty(Mono.just(new Producto()));
    }

    @Override
    public Mono<Void> altaProducto(Producto producto) {
        return productoCodigo(producto.getCodigoProducto())
        .switchIfEmpty(Mono.just(producto).map(p->{
            productos.add(producto);
            return p;
        })).then();
    }

    @Override
    public Mono<Producto> eliminaProducto(int codigo) {
        return productoCodigo(codigo)
                .map(p->{
                    productos.removeIf(pr->pr.getCodigoProducto()==codigo);
                    return p;
                });
    }

    @Override
    public Mono<Producto> actualizaPrecio(int codigo, double precio) {
        return  productoCodigo(codigo)
                .map(p->{
                    p.setPrecio(precio);
                    return p;
        });
    }
    
}
