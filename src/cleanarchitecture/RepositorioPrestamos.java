public interface RepositorioPrestamos {

   void guardar(
      Prestamo p
   );

   boolean disponible(
      String isbn
   );

}