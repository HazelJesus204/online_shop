package com.bas_haz.spring.app.repositories;
import org.springframework.data.jpa.repository.JpaRepository;//Permite que hibernate cree automaticamente operaciones para la base de datos
import com.bas_haz.spring.app.entities.Producto;
public interface ProductoRepository extends JpaRepository<Producto,Long> {//public:accesible desde todo el proyecto,interface:define un contrato,extends JpaRepository:Hereda metodos para la base de datos
//se usa interface porque spring crea la implementacion automaticamente mediante inyeccion de dependecnias y proxies
    
}
