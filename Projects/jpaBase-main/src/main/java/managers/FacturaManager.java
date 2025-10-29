package managers;

import org.example.Articulo;
import org.example.Factura;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FacturaManager {
    EntityManagerFactory emf = null;
    EntityManager em = null;

    public FacturaManager(boolean anularShowSQL) {
        Map<String, Object> properties = new HashMap<>();
        if(anularShowSQL){
            properties.put("hibernate.show_sql", "false");
        }else{
            properties.put("hibernate.show_sql", "true");
        }
        emf = Persistence.createEntityManagerFactory("example-unit", properties);
        em = emf.createEntityManager();
    }

    // EJERCICIO 2: Listar todas las facturas generadas en el último mes
    public List<Factura> getFacturasUltimoMes(){
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaInicio = fechaActual.minusMonths(1);

        String jpql = "FROM Factura WHERE fechaComprobante >= :fechaInicio AND fechaComprobante <= :fechaFin ORDER BY fechaComprobante DESC";
        Query query = em.createQuery(jpql);
        query.setParameter("fechaInicio", fechaInicio);
        query.setParameter("fechaFin", fechaActual);

        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    // EJERCICIO 5: Facturas emitidas en los 3 últimos meses de un cliente específico
    public List<Factura> getFacturasUltimosTresMesesXCliente(Long idCliente){
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaInicio = fechaActual.minusMonths(3);

        String jpql = "FROM Factura WHERE cliente.id = :idCliente " +
                "AND fechaComprobante >= :fechaInicio " +
                "AND fechaComprobante <= :fechaFin " +
                "ORDER BY fechaComprobante DESC";
        Query query = em.createQuery(jpql);
        query.setParameter("idCliente", idCliente);
        query.setParameter("fechaInicio", fechaInicio);
        query.setParameter("fechaFin", fechaActual);

        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    // EJERCICIO 6: Calcular el monto total facturado por un cliente
    public Double getMontoTotalFacturadoXCliente(Long idCliente){
        String jpql = "SELECT SUM(f.total) FROM Factura f WHERE f.cliente.id = :idCliente";
        Query query = em.createQuery(jpql);
        query.setParameter("idCliente", idCliente);

        Double montoTotal = (Double) query.getSingleResult();
        return montoTotal != null ? montoTotal : 0.0;
    }

    // EJERCICIO 7: Listar los Artículos vendidos en una factura
    public List<Articulo> getArticulosVendidosEnFactura(Long idFactura){
        String jpql = "SELECT d.articulo FROM FacturaDetalle d WHERE d.factura.id = :idFactura";
        Query query = em.createQuery(jpql);
        query.setParameter("idFactura", idFactura);

        List<Articulo> articulos = query.getResultList();
        return articulos;
    }

    // EJERCICIO 8: Obtener el Artículo más caro vendido en una factura
    public Articulo getArticuloMasCaroEnFactura(Long idFactura){
        String jpql = "SELECT d.articulo FROM FacturaDetalle d " +
                "WHERE d.factura.id = :idFactura " +
                "ORDER BY d.articulo.precioVenta DESC";
        Query query = em.createQuery(jpql);
        query.setParameter("idFactura", idFactura);
        query.setMaxResults(1);

        Articulo articulo = (Articulo) query.getSingleResult();
        return articulo;
    }

    // EJERCICIO 9: Contar la cantidad total de facturas generadas en el sistema
    public Long contarTotalFacturas(){
        String jpql = "SELECT COUNT(f) FROM Factura f";
        Query query = em.createQuery(jpql);

        Long totalFacturas = (Long) query.getSingleResult();
        return totalFacturas;
    }

    // EJERCICIO 10: Listar las facturas cuyo total es mayor a un valor determinado
    public List<Factura> getFacturasConTotalMayorA(Double valorMinimo){
        String jpql = "FROM Factura WHERE total > :valorMinimo ORDER BY total DESC";
        Query query = em.createQuery(jpql);
        query.setParameter("valorMinimo", valorMinimo);

        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    // EJERCICIO 11: Facturas que contienen un Artículo específico, filtrando por nombre
    public List<Factura> getFacturasConArticuloXNombre(String nombreArticulo){
        String jpql = "SELECT DISTINCT f FROM Factura f " +
                "JOIN f.detallesFactura d " +
                "WHERE d.articulo.denominacion LIKE :nombreArticulo " +
                "ORDER BY f.fechaComprobante DESC";
        Query query = em.createQuery(jpql);
        query.setParameter("nombreArticulo", "%" + nombreArticulo + "%");

        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    // MÉTODOS ORIGINALES
    public List<Factura> getFacturas(){
        String jpql = "SELECT f FROM Factura f";
        Query query = em.createQuery(jpql);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public List<Factura> getFacturasActivas(){
        String jpql = "FROM Factura WHERE fechaBaja IS NULL ORDER BY fechaComprobante DESC";
        Query query = em.createQuery(jpql);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public List<Factura> getFacturasXNroComprobante(Long nroComprobante){
        String jpql = "FROM Factura WHERE nroComprobante = :nroComprobante";
        Query query = em.createQuery(jpql);
        query.setParameter("nroComprobante", nroComprobante);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public List<Factura> buscarFacturasXRangoFechas(LocalDate fechaInicio, LocalDate fechaFin){
        String jpql = "FROM Factura WHERE fechaComprobante >= :fechaInicio AND fechaComprobante <= :fechaFin";
        Query query = em.createQuery(jpql);
        query.setParameter("fechaInicio", fechaInicio);
        query.setParameter("fechaFin", fechaFin);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public Factura getFacturaXPtoVentaXNroComprobante(Integer puntoVenta, Long nroComprobante){
        String jpql = "FROM Factura WHERE puntoVenta = :puntoVenta AND nroComprobante = :nroComprobante";
        Query query = em.createQuery(jpql);
        query.setMaxResults(1);
        query.setParameter("puntoVenta", puntoVenta);
        query.setParameter("nroComprobante", nroComprobante);
        Factura factura = (Factura) query.getSingleResult();
        return factura;
    }

    public List<Factura> getFacturasXCliente(Long idCliente){
        String jpql = "FROM Factura WHERE cliente.id = :idCliente";
        Query query = em.createQuery(jpql);
        query.setParameter("idCliente", idCliente);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public List<Factura> getFacturasXCuitCliente(String cuitCliente){
        String jpql = "FROM Factura WHERE cliente.cuit = :cuitCliente";
        Query query = em.createQuery(jpql);
        query.setParameter("cuitCliente", cuitCliente);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public List<Factura> getFacturasXArticulo(Long idArticulo){
        StringBuilder jpql = new StringBuilder("SELECT fact FROM Factura AS fact ");
        jpql.append(" LEFT OUTER JOIN fact.detallesFactura AS detalle");
        jpql.append(" WHERE detalle.articulo.id = :idArticulo");
        Query query = em.createQuery(jpql.toString());
        query.setParameter("idArticulo", idArticulo);
        List<Factura> facturas = query.getResultList();
        return facturas;
    }

    public Long getMaxNroComprobanteFactura(){
        StringBuilder jpql = new StringBuilder("SELECT MAX(nroComprobante) FROM Factura WHERE fechaBaja IS NULL");
        Query query = em.createQuery(jpql.toString());
        Long maxNroFactura = (Long) query.getSingleResult();
        return maxNroFactura;
    }

    public void cerrarEntityManager(){
        em.close();
        emf.close();
    }
}

