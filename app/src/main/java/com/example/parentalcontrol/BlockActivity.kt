package com.example.parentalcontrol

// import android.os.Bundle
// import androidx.appcompat.app.AppCompatActivity

/**
 * Esta es la Actividad que se muestra encima de una aplicación bloqueada.
 * Su propósito es simple: informar al usuario que no puede usar la app
 * y evitar que interactúe con ella.
 *
 * En una implementación real, esta actividad se lanzaría con un 'Intent'
 * desde el AppMonitorService.
 */
class BlockActivity { //}: AppCompatActivity() {
    // override fun onCreate(savedInstanceState: Bundle?) {
    //     super.onCreate(savedInstanceState)
    //
    //     // Aquí se cargaría la interfaz de usuario de la pantalla de bloqueo.
    //     // Por ejemplo, un layout con un icono de candado y un mensaje grande: "APLICACIÓN BLOQUEADA".
    //     // setContentView(R.layout.activity_block)
    //
    //     // Para evitar que el usuario simplemente presione el botón "atrás" para cerrar esta pantalla
    //     // y volver a la app que quería usar, se necesita lógica adicional.
    //     // Una técnica común es hacer que esta actividad se vuelva a lanzar si se cierra
    //     // mientras la app subyacente sigue siendo una app bloqueada.
    // }
    //
    // override fun onBackPressed() {
    //     // Se podría anular el botón de retroceso para que no haga nada,
    //     // forzando al usuario a ir a la pantalla de inicio.
    //     // super.onBackPressed() // No llamar a super
    // }
}
