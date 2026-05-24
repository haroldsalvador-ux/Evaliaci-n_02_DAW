package com.tecsup.evaluacion02.config;

import com.tecsup.evaluacion02.entity.Categoria;
import com.tecsup.evaluacion02.entity.Producto;
import com.tecsup.evaluacion02.repository.CategoriaRepository;
import com.tecsup.evaluacion02.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoriaRepository.count() == 0) {
            Categoria cat1 = new Categoria();
            cat1.setNombre("Electrónica");
            categoriaRepository.save(cat1);

            Categoria cat2 = new Categoria();
            cat2.setNombre("Hogar");
            categoriaRepository.save(cat2);

            Producto p1 = new Producto();
            p1.setNombre("Laptop");
            p1.setDescripcion("Laptop potente para desarrollo");
            p1.setPrecio(3500.0);
            p1.setStock(10);
            p1.setCategoria(cat1);
            productoRepository.save(p1);

            Producto p2 = new Producto();
            p2.setNombre("Cafetera");
            p2.setDescripcion("Cafetera automática");
            p2.setPrecio(250.0);
            p2.setStock(20);
            p2.setCategoria(cat2);
            productoRepository.save(p2);
        }
    }
}
