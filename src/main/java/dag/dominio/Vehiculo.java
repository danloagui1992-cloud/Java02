package dag.dominio;

public class Vehiculo{

    // Atributos

    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private String cedulaCliente;

    // Constructor

    public Vehiculo(String placa, String marca, String modelo,
                    String anio, String color, String cedulaCliente){

        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;

        int anioINT = Integer.parseInt(anio);
        this.anio = anioINT;

        this.color = color;
        this.cedulaCliente = cedulaCliente;
    }

    // Métodos get

    public String getPlaca(){
        return this.placa;
    }

    public String getMarca(){
        return this.marca;
    }

    public String getModelo(){
        return this.modelo;
    }

    public int getAnio(){
        return this.anio;
    }

    public String getColor(){
        return this.color;
    }

    public String getCedulaCliente(){
        return this.cedulaCliente;
    }

}