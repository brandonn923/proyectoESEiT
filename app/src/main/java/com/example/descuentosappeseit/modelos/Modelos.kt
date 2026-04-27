package com.example.descuentosappeseit.modelos

/**
 * ENUM CLASS: CategoriasDescuento
 * */

enum class CategoriaDescuento(
    val etiqueta: String,
    val emoji: String
){
    TECNOLOGIA("Tecnología", "💻"),
    ROPA("Ropa y Moda", "👕"),
    ALIMENTOS("Alimentos", "🍎"),
    ELECTRODOMESTICOS("Electrodomésticos", "📺"),
    ENTRETENIMIENTO("Entretenimiento", "🍿"),
    VIAJES("Viajes", "✈️")
}

/**
 * DATA CLASS: Descuento
 *
 * Representa un producto con descuento en una tienda.
 * */

data class Descuento(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precioOriginal: Double,
    val porcentajeDescuento: Int,
    val categoria: CategoriaDescuento,
    val esFavorito: Boolean = false,
    val tiempoRestante: String = ""
){
    /**
     * PROPIEDADES CALCULADAS (computed properties)
     * */

    /**Precio final después de aplicar descuento*/
    val precioConDescuento:Double
        get() = precioOriginal - (precioOriginal * porcentajeDescuento/100.0)

    /**Ahorro en dinero*/
    val ahorro: Double
        get() = precioOriginal - precioConDescuento

    /**Texto formateado del porcentaje*/
    val etiquetaDescuento: String
        get() = "$porcentajeDescuento%OFF"
}

/** OBJECT: RepositorioDescuentos*/
object RepositorioDescuento{
    val descuentos: List<Descuento> = listOf(
        Descuento(
            id = 1,
            nombre= "Laptop Ultrabook Pro",
            descripcion= "Procesador i7, 16GB RAM, 512GM SSD. Ideal para programar",
            precioOriginal = 4_500_000.0,
            porcentajeDescuento = 25,
            categoria= CategoriaDescuento.TECNOLOGIA,
            tiempoRestante = "2 días"
        ),
        Descuento(
            id = 2,
            nombre = "Chaqueta Térmica Invierno",
            descripcion = "Impermeable con forro polar interior, ideal para bajas temperaturas",
            precioOriginal = 350_000.0,
            porcentajeDescuento = 40,
            categoria = CategoriaDescuento.ROPA,
            esFavorito = true,
            tiempoRestante = "5 horas"
        ),

        Descuento(
            id = 3,
            nombre = "Pack Café Orgánico",
            descripcion = "Caja de 500g de café premium de origen artesanal",
            precioOriginal = 45_000.0,
            porcentajeDescuento = 15,
            categoria = CategoriaDescuento.ALIMENTOS,
            tiempoRestante = "12 horas"
        ),
        Descuento(
            id = 4,
            nombre = "Freidora de Aire Digital",
            descripcion = "Capacidad de 5.5L, panel táctil y 8 programas automáticos",
            precioOriginal = 580_000.0,
            porcentajeDescuento = 30,
            categoria = CategoriaDescuento.ELECTRODOMESTICOS,
            tiempoRestante = "1 día"
        ),
        Descuento(
            id = 5,
            nombre = "Suscripción Anual Streaming",
            descripcion = "Acceso ilimitado a películas y series en 4K para 4 pantallas",
            precioOriginal = 240_000.0,
            porcentajeDescuento = 50,
            categoria = CategoriaDescuento.ENTRETENIMIENTO,
            esFavorito = true,
            tiempoRestante = "3 días"
        ),
        Descuento(
            id = 6,
            nombre = "Tiquete ida y vuelta Cartagena",
            descripcion = "Vuelo directo con maleta de cabina incluida. Temporada baja",
            precioOriginal = 850_000.0,
            porcentajeDescuento = 75,
            categoria = CategoriaDescuento.VIAJES,
            tiempoRestante = "6 horas"
        )
    )

    /**Filtro de descuento por categoria*/
    fun obtenerPorCategoria(categoria: CategoriaDescuento?): List<Descuento>{
        return categoria?.let { cat->
            descuentos.filter { it.categoria == cat }
        }?: descuentos
    }

    /**Obtener solo descuentos favoritos*/
    fun obtenerFavoritos(): List<Descuento> =
        descuentos.filter { it.esFavorito }

    /**Buscar descuentos por nombre*/
    fun buscar(consulta: String): List<Descuento> =
        descuentos.filter {
            it.nombre.lowercase().contains(consulta.lowercase())
        }
}