package com.example.descuentosappeseit.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.descuentosappeseit.pantallas.PalatalInicio

/**Rutas de navegación
 *
 * */

object Rutas{
    const val INICIO = "inicio"
    const val DETALLE = "detalle" //ruta base
    const val DETALLE_CON_ID = "detalle/{id}"
    const val FAVORITOS = "favoritos"
    const val CALCULADORA = "calculadora"

    fun detalleConId(id:Int) = "$DETALLE/$id"
}

/**COMPOSABLE DE NAVEGACIÓN PRINCIPAL*/
@Composable
fun AppNavegacion(){
    //rememberNavController persiste el navController entre recomposiciones
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.INICIO // Pantalla inicial
    ){
        //DESTINO 1: Pantalla de inicio
        composable(route = Rutas.INICIO){
            PalatalInicio(
                alVerDetalle = { id ->
                    navController.navigate(Rutas.DETALLE)
                },
                alVerFavoritos = {
                    navController.navigate(Rutas.FAVORITOS)
                },
                alVerCalculadora = {
                    navController.navigate(Rutas.CALCULADORA)
                }

            )
        }
    }
}

