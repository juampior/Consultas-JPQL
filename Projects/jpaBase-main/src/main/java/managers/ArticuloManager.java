package managers;

import org.example.Articulo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArticuloManager {
    EntityManagerFactory emf = null;
    EntityManager em = null;

    public ArticuloManager(boolean anularShowSQL) {
        Map<String, Object> properties = new HashMap<>();
        if(anularShowSQL){
            properties.put("hibernate.show_sql", "false");
        }else{
            properties.put("hibernate.show_sql", "true");
        }
        emf = Persistence.createEntityManagerFactory("example-unit", properties);
        em = emf.createEntityManager();
    }

    // EJERCICIO 4: Listar los artículos más vendidos
    public List<Object[]> getArticulosMasVendidos(){
        String jpql = "SELECT d.articulo, SUM(d.cantidad) as totalVendido " +
                "FROM FacturaDetalle d " +
                "GROUP BY d.articulo " +
                "ORDER BY totalVendido DESC";
        Query query = em.createQuery(jpql);
        List<Object[]> resultados = query.getResultList();
        return resultados;
    }

    // EJERCICIO 12: Listar los Artículos filtrando por código parcial
    public List<Articulo> getArticulosXCodigoParcial(String codigoParcial){
        String jpql = "FROM Articulo WHERE codigo LIKE :codigo ORDER BY codigo";
        Query query = em.createQuery(jpql);
        query.setParameter("codigo", "%" + codigoParcial + "%");
        List<Articulo> articulos = query.getResultList();
        return articulos;
    }

    // EJERCICIO 13: Artículos con precio mayor al promedio
    public List<Articulo> getArticulosConPrecioMayorAlPromedio(){
        String jpql = "FROM Articulo a WHERE a.precioVenta > " +
                "(SELECT AVG(a2.precioVenta) FROM Articulo a2) " +
                "ORDER BY a.precioVenta DESC";
        Query query = em.createQuery(jpql);
        List<Articulo> articulos = query.getResultList();
        return articulos;
    }

    // MÉTODO ORIGINAL
    public List<Articulo> getArticulosXDenominacion(String denominacion){
        String jpql = "FROM Articulo WHERE denominacion LIKE :denominacion ORDER BY denominacion";
        Query query = em.createQuery(jpql);
        query.setParameter("denominacion",'%'+denominacion+'%');
        List<Articulo> articulos = query.getResultList();
        return articulos;
    }

    public void cerrarEntityManager(){
        em.close();
        emf.close();
    }
}
