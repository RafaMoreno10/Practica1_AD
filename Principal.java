package es.studium.Practica;

public class Principal
{
    public static void main(String[] args)
    {
        // Estos articulos son para el Cash Wang
        ArticuloAComprar a1 = new ArticuloAComprar("Aceite de oliva", 2, "L");
        ArticuloAComprar a2 = new ArticuloAComprar("Macarrones", 3, "Paquetes");
        ArticuloAComprar a3 = new ArticuloAComprar("Tomate frito", 4, "Botes");
        ArticuloAComprar a4 = new ArticuloAComprar("Agua", 6, "Botellas");
        ArticuloAComprar a5 = new ArticuloAComprar("Pechuga de Pollo", 1, "Kg");

        // Estos articulos son para el Diaz Cadenas
        ArticuloAComprar b1 = new ArticuloAComprar("Barras de Pan", 2, "U");
        ArticuloAComprar b2 = new ArticuloAComprar("Zumo de naranja", 3, "L");
        ArticuloAComprar b3 = new ArticuloAComprar("Detergente", 1, "Botella");
        ArticuloAComprar b4 = new ArticuloAComprar("Arroz bomba", 2, "Kg");
        ArticuloAComprar b5 = new ArticuloAComprar("Chocolate negro", 2, "Tabletas");

        // Crear las listas de la compra
        ListaDeLaCompra cashWang = new ListaDeLaCompra("Cash Wang");
        ListaDeLaCompra diazCadenas = new ListaDeLaCompra("DiazCadenas");

        // Añadir artículos a cada lista
        cashWang.agregarProductoAComprar(a1);
        cashWang.agregarProductoAComprar(a2);
        cashWang.agregarProductoAComprar(a3);
        cashWang.agregarProductoAComprar(a4);
        cashWang.agregarProductoAComprar(a5);

        diazCadenas.agregarProductoAComprar(b1);
        diazCadenas.agregarProductoAComprar(b2);
        diazCadenas.agregarProductoAComprar(b3);
        diazCadenas.agregarProductoAComprar(b4);
        diazCadenas.agregarProductoAComprar(b5);

        // Guardar las listas en sus ficheros
        cashWang.guardarListaEnFichero();
        diazCadenas.guardarListaEnFichero();

        // Mostrar el contenido original de ambas listas
        System.out.println("= CONTENIDO ANTES DE ELIMINAR = \n");
        cashWang.mostrarLista();
        diazCadenas.mostrarLista();

        // Eliminar un artículo de cada lista y actualizar los ficheros
        cashWang.eliminarArticulo("Agua");

        diazCadenas.eliminarArticulo("Detergente");

        // Cargar las listas desde los ficheros para comprobar los cambios
        cashWang.cargarListaDeFichero();
        diazCadenas.cargarListaDeFichero();

        // Mostrar el contenido después de eliminar los artículos
        System.out.println("= CONTENIDO TRAS ELIMINAR = \n");
        cashWang.mostrarLista();
        diazCadenas.mostrarLista();

    }
}
