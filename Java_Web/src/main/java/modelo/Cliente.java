package modelo;

public class Cliente {
    private int id;
    private int idCard;
    private String nombresApe;
    private String contrasena;

    public Cliente() {}

    public Cliente(int id, int idCard, String nombresApe, String contrasena) {
        this.id = id;
        this.idCard = idCard;
        this.nombresApe = nombresApe;
        this.contrasena = contrasena;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdCard() { return idCard; }
    public void setIdCard(int idCard) { this.idCard = idCard; }

    public String getNombresApe() { return nombresApe; }
    public void setNombresApe(String nombresApe) { this.nombresApe = nombresApe; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}
