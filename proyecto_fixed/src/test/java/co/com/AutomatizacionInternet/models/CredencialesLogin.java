package co.com.AutomatizacionInternet.models;

public class CredencialesLogin {

    public static final String ADMIN_CORREO = "admin@rosario.edu.co";
    public static final String PROFESOR_CARLOS = "cmartinez@rosario.edu.co";
    public static final String PROFESOR_LAURA = "lgomez@rosario.edu.co";
    public static final String CONTRASENA = "123456";

    private final String correo;
    private final String contrasena;

    private CredencialesLogin(String correo, String contrasena) {
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public static CredencialesLogin admin() {
        return new CredencialesLogin(ADMIN_CORREO, CONTRASENA);
    }

    public static CredencialesLogin profesorCarlos() {
        return new CredencialesLogin(PROFESOR_CARLOS, CONTRASENA);
    }
}