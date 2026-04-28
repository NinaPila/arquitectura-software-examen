public class CatalogoAdapter
implements CatalogoBiblioteca {

   private CatalogoCETYS cetys;

   public CatalogoAdapter(
      CatalogoCETYS cetys){

      this.cetys = cetys;
   }

   @Override
   public Libro buscarLibro(
      String isbn){

      ResultadoSOAP r=
       cetys.consultarObra(
         isbn,
         "XML"
       );

      return convertir(r);
   }


   private Libro convertir(
      ResultadoSOAP r){

      return new Libro(
         r.getTitulo(),
         r.getAutor()
      );

   }

}