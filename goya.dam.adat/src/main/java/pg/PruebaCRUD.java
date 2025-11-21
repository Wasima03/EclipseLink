package pg;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class PruebaCRUD {
	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadPersonas");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction transaction = em.getTransaction();
    
	
	public static void main(String[] args) {
		try {
		addPersona("Laura",45);
		addPersona("Pepe",89);
		mostrarPersonas();
		actualizarEdad("Laura",23);
		mostrarPersonas();
		eliminarPersona("Laura",23);
		mostrarPersonas();
		}finally {
			emf.close();
			em.close();
		}
		
	}
		
        
		public static void addPersona(String nombre,int edad) {
			transaction.begin();
			Persona p = new Persona();
			p.setNombre(nombre);
			p.setEdad(edad);
			
			em.persist(p);
			System.out.println("Persona añadida");
			transaction.commit();		
	}
		public static void mostrarPersonas() {
			transaction.begin();
			System.out.println("Mostrando personas:");
			List<Persona> personas = em.createQuery("SELECT p FROM Persona p", Persona.class).getResultList();

			for (Persona p : personas) {
				System.out.println("Nombre: " + p.getNombre() + ", Edad: " + p.getEdad());
			}
			
			em.getTransaction().commit();
		}
		
		public static void actualizarEdad(String id,int edad) {
			transaction.begin();
			Persona p = em.find(Persona.class,id);
			p.setEdad(edad);
			em.merge(p);
			System.out.println("Datos actualizados");
			transaction.commit();
		}
		
		public static void eliminarPersona(String nombre, int edad) {
			transaction.begin();
			List<Persona> personas = em.createQuery("SELECT p FROM Persona p", Persona.class).getResultList();
			for (Persona p:personas) {
				if(p.getNombre()==nombre && p.getEdad()==edad) {
					personas.remove(p);
				}
			}
			System.out.println("Persona eliminada");
			transaction.commit();
			
		}

}
