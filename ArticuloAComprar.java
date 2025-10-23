package es.studium.Practica;

public class ArticuloAComprar
{
    private String descripcion;
    private double cantidad;
    private String unidad;

    // Constructor 
    public ArticuloAComprar(String descripcion, double cantidad, String unidad)
    {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    // Constructor sin parámetros
    public ArticuloAComprar()
    {
    }

    // Getters and Setters
    public String getDescripcion()
    {
        return descripcion;
    }


    public void setDescripcion(String descripcion)
    {
        this.descripcion = descripcion;
    }


    public double getCantidad()
    {
        return cantidad;
    }


    public void setCantidad(double cantidad)
    {
        this.cantidad = cantidad;
    }


    public String getUnidad()
    {
        return unidad;
    }


    public void setUnidad(String unidad)
    {
        this.unidad = unidad;
    }

    // Con el toString mostramos facil todo por consola.
    @Override
    public String toString()
    {
        return descripcion + " - " + cantidad + " " + unidad;
    }
}
