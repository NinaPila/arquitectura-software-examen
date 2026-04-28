import java.util.Date;

public class SolicitudPrestamo {

 private final Estudiante estudiante;
 private final Libro libro;
 private final Date fechaDevolucion;

 private final String notasEspeciales;
 private final boolean renovacionAutomatica;
 private final int numRenovaciones;


 private SolicitudPrestamo(
   Builder builder){

   this.estudiante=
      builder.estudiante;

   this.libro=
      builder.libro;

   this.fechaDevolucion=
      builder.fechaDevolucion;

   this.notasEspeciales=
      builder.notasEspeciales;

   this.renovacionAutomatica=
      builder.renovacionAutomatica;

   this.numRenovaciones=
      builder.numRenovaciones;

 }



 public static class Builder {

   private Estudiante estudiante;
   private Libro libro;
   private Date fechaDevolucion;

   private String notasEspeciales=null;
   private boolean renovacionAutomatica=false;
   private int numRenovaciones=1;



   public Builder estudiante(
      Estudiante e){

      this.estudiante=e;
      return this;
   }


   public Builder libro(
      Libro l){

      this.libro=l;
      return this;
   }


   public Builder fecha(
      Date f){

      this.fechaDevolucion=f;
      return this;
   }


   public Builder notas(
      String n){

      this.notasEspeciales=n;
      return this;
   }


   public Builder renovacion(
      boolean r){

      this.renovacionAutomatica=r;
      return this;
   }


   public Builder numRenovaciones(
      int n){

      this.numRenovaciones=n;
      return this;
   }



   public SolicitudPrestamo construir(){

      validar();

      return new SolicitudPrestamo(
        this);

   }



   private void validar(){

      if(estudiante==null ||
         libro==null ||
         fechaDevolucion==null){

         throw new IllegalStateException(
          "Campos obligatorios faltantes");
      }

   }

 }

}