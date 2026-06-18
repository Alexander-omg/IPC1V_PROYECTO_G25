package orden;

public class Orden {

    private String idOrden;
    private String descripcion;
    private double pesoPaquete;
    private int destinoX;
    private int destinoY;
    private String estado;
    private String idVehiculoAsignado;

    public Orden(String idOrden, String descripcion, double pesoPaquete,
                 int destinoX, int destinoY, String estado,
                 String idVehiculoAsignado) {

        this.idOrden = idOrden;
        this.descripcion = descripcion;
        this.pesoPaquete = pesoPaquete;
        this.destinoX = destinoX;
        this.destinoY = destinoY;
        this.estado = estado;
        this.idVehiculoAsignado = idVehiculoAsignado;
    }

    public String getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(String idOrden) {
        this.idOrden = idOrden;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPesoPaquete() {
        return pesoPaquete;
    }

    public void setPesoPaquete(double pesoPaquete) {
        this.pesoPaquete = pesoPaquete;
    }

    public int getDestinoX() {
        return destinoX;
    }

    public void setDestinoX(int destinoX) {
        this.destinoX = destinoX;
    }

    public int getDestinoY() {
        return destinoY;
    }

    public void setDestinoY(int destinoY) {
        this.destinoY = destinoY;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdVehiculoAsignado() {
        return idVehiculoAsignado;
    }

    public void setIdVehiculoAsignado(String idVehiculoAsignado) {
        this.idVehiculoAsignado = idVehiculoAsignado;
    }
}
//Reegistro de orden//
