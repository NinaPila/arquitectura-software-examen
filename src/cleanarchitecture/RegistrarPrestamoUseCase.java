public class RegistrarPrestamoUseCase {

 private RepositorioPrestamos repo;


 public RegistrarPrestamoUseCase(
   RepositorioPrestamos repo){

   this.repo=repo;
 }


 public void ejecutar(
 SolicitudPrestamo s){

   if(!repo.disponible(
      s.getLibro().getIsbn()
   )){

      throw new RuntimeException(
      "Libro no disponible");

   }

   repo.guardar(
      new Prestamo(s)
   );

 }

}