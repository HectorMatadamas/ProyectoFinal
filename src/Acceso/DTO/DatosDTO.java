package Acceso.DTO;


public class DatosDTO {

    private int ID;
    private String Nombre;
    private int Edad;
    private String Correo;
        
    public DatosDTO(int id, String nombre, int edad, String correo) {
        this.ID = id;
        this.Nombre = nombre;
        this.Edad = edad;
        this.Correo = correo;
    }

    public int getId() {
        return ID;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getEdad() {
        return Edad;
    }
    
    public String getCorreo() {
        return Correo;
    }
}
