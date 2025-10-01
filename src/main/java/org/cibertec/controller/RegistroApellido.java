package org.cibertec.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.cibertec.model.Inventario;
import org.cibertec.model.Producto;

import java.util.Scanner;

public class RegistroApellido {
    public static void main(String[] args) {
        
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Examen_T01");
        EntityManager em = emf.createEntityManager();

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Registro de Inventario ===");
            System.out.print("ID del producto: ");
            int idProd = sc.nextInt();
            sc.nextLine(); // limpiar 

            System.out.print("Costo de ingreso: ");
            double costo = sc.nextDouble();
            sc.nextLine();

            System.out.print("Motivo de ingreso: ");
            String motivo = sc.nextLine();

            // Buscar producto
            Producto producto = em.find(Producto.class, idProd);
            if (producto == null) {
                System.out.println("Error: El producto con ID " + idProd + " no existe.");
                return;
            }

            // Crear inventario
            Inventario inv = new Inventario();
            inv.setIdProd(idProd);
            inv.setCostIngreso(costo);
            inv.setMotIngreso(motivo);

            // Persistir inventario
            em.getTransaction().begin();
            em.persist(inv);
            em.getTransaction().commit();

            System.out.println("✅ Inventario registrado con éxito. Nro: " + inv.getNroInventario());

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("❌ Error al registrar inventario: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
            sc.close();
        }
    }
}