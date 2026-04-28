public class AuditoriaLogger {

private static AuditoriaLogger instancia;

private AuditoriaLogger(){}

public static synchronized
AuditoriaLogger getInstancia(){

if(instancia==null)
instancia=new AuditoriaLogger();

return instancia;
}

public void registrar(
String evento,
String usuario){

System.out.println(
usuario + " " + evento);

}

}