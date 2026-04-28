public class MongoRepositorioPrestamos
implements RepositorioPrestamos{

 public void guardar(
 Prestamo p){

   System.out.println(
   "Guardando en Mongo");
 }

 public boolean disponible(
 String isbn){

   return true;
 }

}