package com.bas_haz.spring.app.repositories;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;//Permite que hibernate cree automaticamente operaciones para la base de datos
import org.springframework.stereotype.Repository;

import com.bas_haz.spring.app.entities.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto,Long> {//public:accesible desde todo el proyecto,interface:define un contrato,extends JpaRepository:Hereda metodos para la base de datos
//se usa interface porque spring crea la implementacion automaticamente mediante inyeccion de dependecnias y proxies
    List<Producto> findByNombre(String nombre );
    List<Producto> findByPrecio(BigDecimal precio);
    List<Producto> findByStock(Integer stock);
}
