public class Ejercicio39 {
    public static void main(String[] args) {
        System.out.println("Información sobre tu ordenador:");
        String sistemaO= System.getProperty("os.name");
        System.out.println("Sistema operativo: " + sistemaO);
        String version=System.getProperty("os.version");
        System.out.println("Versión del sistema operativo: " + version);
        String arquitectura=System.getProperty("os.arch");
        System.out.println("Arquitectura del sistema operativo; " + arquitectura);
        String usuario=System.getProperty("user.home");
        System.out.println("Usuario actual; " + usuario);
        String carpetaArchivos=System.getProperty("file.separator");
        System.out.println("Carpeta de archivos temporales; " +carpetaArchivos );
    }
}
