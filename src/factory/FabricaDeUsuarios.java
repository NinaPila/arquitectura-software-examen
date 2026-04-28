public class FabricaDeUsuarios {

    public Usuario crear(
        String tipo){

        switch(tipo){

            case "est":
                return new Estudiante();

            case "bib":
                return new Bibliotecario();

            case "admin":
                return new Admin();

            case "posgrado":
                return new Posgrado();

            default:
               throw new IllegalArgumentException(
                "Tipo inválido");

        }

    }

}   