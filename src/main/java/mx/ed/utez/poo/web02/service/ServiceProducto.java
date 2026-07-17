package mx.ed.utez.poo.web02.service;

import mx.ed.utez.poo.web02.dao.DaoProducto;
import mx.ed.utez.poo.web02.model.BeanProducto;

import java.util.List;

public class ServiceProducto {
    public List<BeanProducto> consultarProductos() {
        DaoProducto miDao = new DaoProducto();
        List< BeanProducto> listProductos = miDao.consultarProductos();
        return listProductos;
    }
}
