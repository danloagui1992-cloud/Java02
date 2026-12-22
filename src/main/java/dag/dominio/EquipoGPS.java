package dag.dominio;

import java.math.BigDecimal;

public class EquipoGPS{

    // Atributos

    private String imei;
    private String marca;
    private String modelo;
    private BigDecimal precio;
    private String estado;

    // Constructor

    public EquipoGPS(String imei, String marca, String modelo,
                     String precio, String estado){

        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;

        BigDecimal precioBD = new BigDecimal(precio);
        this.precio = precioBD;

        this.estado = estado;
    }

    // Métodos get

    public String getImei(){
        return this.imei;
    }

    public String getMarca(){
        return this.marca;
    }

    public String getModelo(){
        return this.modelo;
    }

    public BigDecimal getPrecio(){
        return this.precio;
    }

    public String getEstado(){
        return this.estado;
    }

}
