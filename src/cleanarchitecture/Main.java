public class Main {

public static void main(
String[] args){

RepositorioPrestamos repo=
new MySQLRepositorioPrestamos();

RegistrarPrestamoUseCase uc=
new RegistrarPrestamoUseCase(
repo
);

}

}