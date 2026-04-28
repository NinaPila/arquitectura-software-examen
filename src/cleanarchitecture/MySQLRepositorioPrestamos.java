public class MySQLRepositorioPrestamos
implements RepositorioPrestamos {

 public void guardar(
 Prestamo p){

   System.out.println(
    "Guardando en MySQL");
 }

 public boolean disponible(
 String isbn){

   return true;
 }

}