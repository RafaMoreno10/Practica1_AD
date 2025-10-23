package es.studium.Practica;

import java.io.*;
import java.util.*;

public class ListaDeLaCompra
{
    private String nombreLista;
    private List<ArticuloAComprar> articulos = new ArrayList<>();

    // Constructor por defecto
    public ListaDeLaCompra()
    {
    }

    // Constructor con nombre de lista
    public ListaDeLaCompra(String nombreLista)
    {
        this.nombreLista = nombreLista;
    }

    // Getter y setter del nombre de la lista
    public String getNombreLista()
    {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista)
    {
        this.nombreLista = nombreLista;
    }

    // Devuelve la lista completa de artículos
    public List<ArticuloAComprar> getArticulos()
    {
        return articulos;
    }

    // Agrega un nuevo artículo a la lista
    public void agregarProductoAComprar(ArticuloAComprar articulo)
    {
        articulos.add(articulo);
    }

    // Elimina un artículo por su descripción y actualiza el fichero
    public void eliminarArticulo(String descripcionArticulo)
    {
        articulos.removeIf(a -> a.getDescripcion().equalsIgnoreCase(descripcionArticulo));
        actualizarFichero();
    }

    // Guarda el contenido actual de la lista en un fichero de texto
    public void guardarListaEnFichero()
    {
        if (nombreLista == null || nombreLista.trim().isEmpty())
        {
            return;
        }
        File f = new File(nombreLista + ".txt");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f)))
        {
            for (ArticuloAComprar a : articulos)
            {
                bw.write(a.getDescripcion() + ";" + a.getCantidad() + ";" + a.getUnidad());
                bw.newLine();
            }
        }
        catch (IOException e)
        {
            System.out.println("Error al guardar la lista: " + e.getMessage());
        }
    }

    // Cargamos los artículos desde el fichero de la lista.
    public void cargarListaDeFichero()
    {
        articulos.clear();
        if (nombreLista == null || nombreLista.trim().isEmpty())
        {
            return;
        }
        File f = new File(nombreLista + ".txt");
        if (!f.exists())
        {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f)))
        {
            String linea;
            while ((linea = br.readLine()) != null)
            {
                String[] partes = linea.split(";");
                if (partes.length == 3)
                {
                    String desc = partes[0];
                    double cant;
                    try
                    {
                        cant = Double.parseDouble(partes[1]);
                    }
                    catch (NumberFormatException nfe)
                    {
                        cant = 0.0;
                    }
                    String unid = partes[2];
                    articulos.add(new ArticuloAComprar(desc, cant, unid));
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Error al leer el fichero de la lista: " + e.getMessage());
        }
    }

    // Muestra el contenido de la lista
    public void mostrarLista()
    {
        System.out.println("Lista de la compra: " + (nombreLista != null ? nombreLista : "(sin nombre)"));
        for (ArticuloAComprar a : articulos)
        {
            System.out.println(" - " + a.toString());
        }
        System.out.println();
    }

    // Con esto se actualiza el fichero cuando eliminamos o modificamos los articulos.
    private void actualizarFichero()
    {
        guardarListaEnFichero();
    }
}
