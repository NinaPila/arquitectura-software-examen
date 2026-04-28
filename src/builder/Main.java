import java.util.Date;

public class Main {

public static void main(String[] args){

Estudiante e=
new Estudiante("Ana");

Libro l=
new Libro("Patrones");


/* Caso minimo */
SolicitudPrestamo s1=
new SolicitudPrestamo.Builder()
.estudiante(e)
.libro(l)
.fecha(new Date())
.construir();



/* Con notas */
SolicitudPrestamo s2=
new SolicitudPrestamo.Builder()
.estudiante(e)
.libro(l)
.fecha(new Date())
.notas("Uso para tesis")
.construir();



/* Con renovaciones */
SolicitudPrestamo s3=
new SolicitudPrestamo.Builder()
.estudiante(e)
.libro(l)
.fecha(new Date())
.renovacion(true)
.numRenovaciones(3)
.construir();


}

}