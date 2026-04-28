public class Main {

 public static void main(
 String[] args){

   FabricaDeUsuarios fabrica =
      new FabricaDeUsuarios();

   Usuario u1=
     fabrica.crear("est");

   Usuario u2=
     fabrica.crear("admin");

   u1.acceder();
   u2.acceder();

 }

}