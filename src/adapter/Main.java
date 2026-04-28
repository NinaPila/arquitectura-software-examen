public class Main {

public static void main(
String[] args){

CatalogoBiblioteca catalogo=
new CatalogoAdapter(
 new CatalogoCETYS()
);

catalogo.buscarLibro(
"978-123");

}

}