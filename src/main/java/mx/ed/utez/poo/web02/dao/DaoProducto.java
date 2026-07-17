package mx.ed.utez.poo.web02.dao;

import mx.ed.utez.poo.web02.model.BeanProducto;
import mx.ed.utez.poo.web02.util.Conexion;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DaoProducto {
    public List<BeanProducto> consultarProductos() {
        List<BeanProducto> listaProductos = new ArrayList<>();

        try(Connection conexion = Conexion.getConexion()){
            Statement statement = conexion.createStatement();
            ResultSet rs = statement.executeQuery("select * from producto");
            While(rs.next());{
                BeanProducto producto = new BeanProducto();
                producto.setId(rs.getInt("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecio(rs.getDouble("precio"));
                listaProductos.add(producto);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return listaProductos;
    }

    private void While(boolean next) {
    }
}
