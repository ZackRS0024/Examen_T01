package org.cibertec.controller;

import org.cibertec.model.Inventario;
import org.cibertec.model.Producto;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class ListadoApellido {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Examen_T01");
        EntityManager em = emf.createEntityManager();

        try {
            System.out.println("=== LISTADO DE INVENTARIOS ===");

            // Consulta todos los inventarios
            List<Inventario> lista = em.createQuery("SELECT i FROM Inventario i", Inventario.class).getResultList();

            if (lista.isEmpty()) {
                System.out.println("No hay inventarios registrados.");
            } else {
                for (Inventario inv : lista) {
                    // Buscar producto relacionado
                    Producto prod = em.find(Producto.class, inv.getIdProd());

                    System.out.println("-------------------------------");
                    System.out.println("Nro Inventario : " + inv.getNroInventario());
                    System.out.println("Fecha          : " + inv.getFecha());
                    System.out.println("Producto       : " + (prod != null ? prod.getNomProd() : "No encontrado"));
                    System.out.println("Categoría (ID) : " + (prod != null ? prod.getIdCate() : "-"));
                    System.out.println("Costo Ingreso  : " + inv.getCostIngreso());
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Error al listar inventarios: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}
