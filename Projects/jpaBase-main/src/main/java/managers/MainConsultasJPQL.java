package managers;

import funciones.FuncionApp;
import org.example.*;

import java.time.LocalDate;
import java.util.List;

public class MainConsultasJPQL {

    static boolean anularShowSQL = false;

    public static void main(String[] args) {
        System.out.println("========== TRABAJO PRÁCTICO JPQL ==========\n");

        // EJERCICIO 1
        System.out.println("===== EJERCICIO 1: Listar todos los clientes =====");
        ejercicio1();

        // EJERCICIO 2
        System.out.println("\n===== EJERCICIO 2: Facturas del último mes =====");
        ejercicio2();

        // EJERCICIO 3
        System.out.println("\n===== EJERCICIO 3: Cliente con más facturas =====");
        ejercicio3();

        // EJERCICIO 4
        System.out.println("\n===== EJERCICIO 4: Artículos más vendidos =====");
        ejercicio4();

        // EJERCICIO 5
        System.out.println("\n===== EJERCICIO 5: Facturas últimos 3 meses de un cliente =====");
        ejercicio5();

        // EJERCICIO 6
        System.out.println("\n===== EJERCICIO 6: Monto total facturado por cliente =====");
        ejercicio6();

        // EJERCICIO 7
        System.out.println("\n===== EJERCICIO 7: Artículos vendidos en una factura =====");
        ejercicio7();

        // EJERCICIO 8
        System.out.println("\n===== EJERCICIO 8: Artículo más caro en una factura =====");
        ejercicio8();

        // EJERCICIO 9
        System.out.println("\n===== EJERCICIO 9: Total de facturas =====");
        ejercicio9();

        // EJERCICIO 10
        System.out.println("\n===== EJERCICIO 10: Facturas con total mayor a 100 =====");
        ejercicio10();

        // EJERCICIO 11
        System.out.println("\n===== EJERCICIO 11: Facturas que contienen 'Manzana' =====");
        ejercicio11();

        // EJERCICIO 12
        System.out.println("\n===== EJERCICIO 12: Artículos por código parcial =====");
        ejercicio12();

        // EJERCICIO 13
        System.out.println("\n===== EJERCICIO 13: Artículos con precio mayor al promedio =====");
        ejercicio13();

        // EJERCICIO 14
        System.out.println("\n===== EJERCICIO 14: Explicación de EXISTS =====");
        ejercicio14();
    }

    public static void ejercicio1(){
        ClienteManager mCliente = new ClienteManager(anularShowSQL);
        try {
            List<Cliente> clientes = mCliente.getAllClientes();
            System.out.println("Total de clientes: " + clientes.size());
            for(Cliente cli : clientes){
                System.out.println("- " + cli.getRazonSocial() + " (CUIT: " +
                        FuncionApp.formatCuitConGuiones(cli.getCuit()) + ")");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mCliente.cerrarEntityManager();
        }
    }

    public static void ejercicio2(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            List<Factura> facturas = mFactura.getFacturasUltimoMes();
            System.out.println("Facturas del último mes: " + facturas.size());
            for(Factura fact : facturas){
                System.out.println("- Factura " + fact.getStrProVentaNroComprobante() +
                        " - Fecha: " + FuncionApp.formatLocalDateToString(fact.getFechaComprobante()) +
                        " - Total: $" + FuncionApp.getFormatMilDecimal(fact.getTotal(), 2));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio3(){
        ClienteManager mCliente = new ClienteManager(anularShowSQL);
        try {
            Cliente cliente = mCliente.getClienteConMasFacturas();
            System.out.println("Cliente con más facturas: " + cliente.getRazonSocial());
            System.out.println("Total de facturas: " + cliente.getFacturas().size());
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mCliente.cerrarEntityManager();
        }
    }

    public static void ejercicio4(){
        ArticuloManager mArticulo = new ArticuloManager(anularShowSQL);
        try {
            List<Object[]> resultados = mArticulo.getArticulosMasVendidos();
            System.out.println("Artículos más vendidos:");
            for(Object[] resultado : resultados){
                Articulo articulo = (Articulo) resultado[0];
                Double cantidadVendida = (Double) resultado[1];
                System.out.println("- " + articulo.getDenominacion() +
                        " - Cantidad vendida: " + cantidadVendida.intValue() + " unidades");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mArticulo.cerrarEntityManager();
        }
    }

    public static void ejercicio5(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Long idCliente = 1L; // Cambiar por un ID válido
            List<Factura> facturas = mFactura.getFacturasUltimosTresMesesXCliente(idCliente);
            System.out.println("Facturas del cliente " + idCliente + " en los últimos 3 meses: " + facturas.size());
            for(Factura fact : facturas){
                System.out.println("- Factura " + fact.getStrProVentaNroComprobante() +
                        " - Fecha: " + FuncionApp.formatLocalDateToString(fact.getFechaComprobante()));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio6(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Long idCliente = 1L; // Cambiar por un ID válido
            Double montoTotal = mFactura.getMontoTotalFacturadoXCliente(idCliente);
            System.out.println("Monto total facturado al cliente " + idCliente + ": $" +
                    FuncionApp.getFormatMilDecimal(montoTotal, 2));
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio7(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Long idFactura = 1L; // Cambiar por un ID válido
            List<Articulo> articulos = mFactura.getArticulosVendidosEnFactura(idFactura);
            System.out.println("Artículos en la factura " + idFactura + ":");
            for(Articulo art : articulos){
                System.out.println("- " + art.getDenominacion() + " - Precio: $" +
                        FuncionApp.getFormatMilDecimal(art.getPrecioVenta(), 2));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio8(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Long idFactura = 1L; // Cambiar por un ID válido
            Articulo articulo = mFactura.getArticuloMasCaroEnFactura(idFactura);
            System.out.println("Artículo más caro en la factura " + idFactura + ":");
            System.out.println("- " + articulo.getDenominacion() + " - Precio: $" +
                    FuncionApp.getFormatMilDecimal(articulo.getPrecioVenta(), 2));
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio9(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Long total = mFactura.contarTotalFacturas();
            System.out.println("Total de facturas en el sistema: " + total);
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio10(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            Double valorMinimo = 100.0;
            List<Factura> facturas = mFactura.getFacturasConTotalMayorA(valorMinimo);
            System.out.println("Facturas con total mayor a $" + valorMinimo + ": " + facturas.size());
            for(Factura fact : facturas){
                System.out.println("- Factura " + fact.getStrProVentaNroComprobante() +
                        " - Total: $" + FuncionApp.getFormatMilDecimal(fact.getTotal(), 2));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio11(){
        FacturaManager mFactura = new FacturaManager(anularShowSQL);
        try {
            String nombreArticulo = "Manzana";
            List<Factura> facturas = mFactura.getFacturasConArticuloXNombre(nombreArticulo);
            System.out.println("Facturas que contienen '" + nombreArticulo + "': " + facturas.size());
            for(Factura fact : facturas){
                System.out.println("- Factura " + fact.getStrProVentaNroComprobante() +
                        " - Cliente: " + fact.getCliente().getRazonSocial());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mFactura.cerrarEntityManager();
        }
    }

    public static void ejercicio12(){
        ArticuloManager mArticulo = new ArticuloManager(anularShowSQL);
        try {
            String codigoParcial = "17";
            List<Articulo> articulos = mArticulo.getArticulosXCodigoParcial(codigoParcial);
            System.out.println("Artículos con código que contiene '" + codigoParcial + "': " + articulos.size());
            for(Articulo art : articulos){
                System.out.println("- Código: " + art.getCodigo() + " - " + art.getDenominacion());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mArticulo.cerrarEntityManager();
        }
    }

    public static void ejercicio13(){
        ArticuloManager mArticulo = new ArticuloManager(anularShowSQL);
        try {
            List<Articulo> articulos = mArticulo.getArticulosConPrecioMayorAlPromedio();
            System.out.println("Artículos con precio mayor al promedio: " + articulos.size());
            for(Articulo art : articulos){
                System.out.println("- " + art.getDenominacion() + " - Precio: $" +
                        FuncionApp.getFormatMilDecimal(art.getPrecioVenta(), 2));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            mArticulo.cerrarEntityManager();
        }
    }

    public static void ejercicio14(){
        System.out.println("EXPLICACIÓN DE LA CLÁUSULA EXISTS:");
        System.out.println("\nLa cláusula EXISTS se utiliza para verificar si existe al menos un registro");
        System.out.println("que cumpla con una condición en una subconsulta.");
        System.out.println("\nEjemplo aplicado al modelo:");
        System.out.println("\n// Obtener clientes que tienen al menos una factura");
        System.out.println("String jpql = \"SELECT c FROM Cliente c WHERE EXISTS \" +");
        System.out.println("              \"(SELECT f FROM Factura f WHERE f.cliente = c)\";");
        System.out.println("\n// Obtener artículos que han sido vendidos al menos una vez");
        System.out.println("String jpql = \"SELECT a FROM Articulo a WHERE EXISTS \" +");
        System.out.println("              \"(SELECT d FROM FacturaDetalle d WHERE d.articulo = a)\";");
        System.out.println("\n// Obtener clientes que tienen facturas con total mayor a 1000");
        System.out.println("String jpql = \"SELECT c FROM Cliente c WHERE EXISTS \" +");
        System.out.println("              \"(SELECT f FROM Factura f WHERE f.cliente = c AND f.total > 1000)\";");

        System.out.println("\n\nVENTAJAS DE EXISTS:");
        System.out.println("- Retorna TRUE tan pronto encuentra el primer registro que cumple la condición");
        System.out.println("- Es más eficiente que COUNT(*) cuando solo necesitas saber si existe");
        System.out.println("- Se puede usar con NOT EXISTS para verificar la ausencia de registros");

        System.out.println("\n\nEJEMPLO PRÁCTICO - Implementación:");
        ejemploExistsEnPractica();
    }

    public static void ejemploExistsEnPractica(){
        ClienteManager mCliente = new ClienteManager(anularShowSQL);
        try {
            // Ejemplo: Obtener clientes que tienen al menos una factura
            String jpql = "SELECT c FROM Cliente c WHERE EXISTS " +
                    "(SELECT f FROM Factura f WHERE f.cliente = c)";

            List<Cliente> clientesConFacturas = mCliente.em.createQuery(jpql).getResultList();

            System.out.println("\nClientes que tienen al menos una factura: " + clientesConFacturas.size());
            for(Cliente cli : clientesConFacturas){
                System.out.println("- " + cli.getRazonSocial());
            }

            // Ejemplo con NOT EXISTS: Clientes sin facturas
            String jpqlNot = "SELECT c FROM Cliente c WHERE NOT EXISTS " +
                    "(SELECT f FROM Factura f WHERE f.cliente = c)";

            List<Cliente> clientesSinFacturas = mCliente.em.createQuery(jpqlNot).getResultList();

            System.out.println("\nClientes que NO tienen facturas: " + clientesSinFacturas.size());
            for(Cliente cli : clientesSinFacturas){
                System.out.println("- " + cli.getRazonSocial());
            }

        } catch (Exception ex) {
            System.out.println("Error en ejemplo EXISTS: " + ex.getMessage());
        } finally {
            mCliente.cerrarEntityManager();
        }
    }
}
