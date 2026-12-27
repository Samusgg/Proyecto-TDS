package es.um.proyecto.tds.arranque;

import java.time.LocalDate;
import java.util.List;

import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Divisa;
import es.um.proyecto.tds.modelo.Registro;
import es.um.proyecto.tds.repositorio.FactoryDAO;
import es.um.proyecto.tds.repositorio.RegistroDAO;
import es.um.proyecto.tds.repositorio.CategoriaDAO;
import es.um.proyecto.tds.repositorio.SQLiteConection;

public class App {
    public static void main(String[] args) {
       
    	try {
			SQLiteConection.crearBaseDatos();
			
			FactoryDAO factoryDAO = FactoryDAO.getFactoryDAO();
			RegistroDAO registroDAO = factoryDAO.getRegistroDAO();
			CategoriaDAO categoriaDAO = factoryDAO.getCategoriaDAO();
			
			Categoria categoria = new Categoria();
			categoria.setNombre("Alimentación");
			categoriaDAO.crear(categoria);
			
			Registro registro = new Registro();
			registro.setCantidad(100);
			registro.setCategoria(categoria.getNombre());
			registro.setCantidad(5);
			registro.setDivisa(Divisa.EUR);
			registro.setFecha(LocalDate.now());
			registro.setConcepto("Esto es una prueba.");
			registro.setMetodoPago("Bizum");
			registroDAO.crear(registro);
			
			System.out.printf("Id: %d\n", registro.getId());
			
			List<Registro> listaR = registroDAO.getAll();
			
			for(Registro r : listaR) {
			    System.out.printf("Id: %d | Cantidad: %d | Categoría: %s | Fecha: %s | Concepto: %s | Método de pago: %s%n",
			            r.getId(),
			            r.getCantidad(),
			            r.getCategoria(),
			            r.getFecha(),
			            r.getConcepto(),
			            r.getMetodoPago()
			    );
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
