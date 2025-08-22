package com.example.parentalcontrol

// En un proyecto real, estas importaciones vendrían del SDK de Android.
// import android.app.Service
// import android.content.Intent
// import android.os.IBinder

/**
 * Este es el Servicio que se ejecutará en segundo plano.
 * Su trabajo es monitorear constantemente la aplicación que está en primer plano
 * para verificar si es una de las aplicaciones bloqueadas.
 */
class AppMonitorService { //}: Service() {
    // Lista simulada de apps bloqueadas. En una app real, esta lista se obtendría
    // desde una base de datos local o un servidor, y sería configurable por los padres.
    private val blockedApps = setOf("com.instagram.android", "com.zhiliaoapp.musically", "com.google.android.youtube")

    // override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
    //     println("Servicio de monitoreo iniciado.")
    //     // En una app real, iniciaríamos un hilo para no bloquear el hilo principal de la UI.
    //     // Thread { startMonitoring() }.start()
    //     return 1 // START_STICKY
    // }

    private fun startMonitoring() {
        // Este bucle se ejecutaría continuamente en segundo plano.
        while(true) {
            val foregroundApp = getForegroundApp()
            println("App en primer plano: $foregroundApp")

            if (foregroundApp != null && foregroundApp in blockedApps) {
                println("¡¡APP BLOQUEADA DETECTADA: $foregroundApp!!")
                // INTEGRACIÓN: Se llama a la función para lanzar la pantalla de bloqueo.
                launchBlockScreen()
            }

            // Pausamos por un breve momento para no consumir demasiada batería.
            // En una implementación real, se usarían mecanismos más eficientes que un bucle con sleep.
            // Thread.sleep(1000)
        }
    }

    /**
     * Simula el lanzamiento de la BlockActivity.
     * En una app real, esto construiría y ejecutaría un Intent de Android.
     */
    private fun launchBlockScreen() {
        // --- INICIO DEL CÓDIGO SIMULADO DE ANDROID ---
        /*
        // Se crea un 'Intent' para lanzar nuestra BlockActivity.
        val intent = Intent(context, BlockActivity::class.java)
        // Flags para lanzar una actividad desde fuera de otra actividad (desde un servicio).
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
        */
        // --- FIN DEL CÓDIGO SIMULADO DE ANDROID ---
        println(">>> ¡Lanzando BlockActivity para bloquear la pantalla! <<<")
    }

    /**
     * Obtiene el nombre del paquete de la aplicación en primer plano.
     * Utiliza la API UsageStatsManager. Requiere que el usuario conceda el permiso
     * "Apps with usage access" en los ajustes del sistema.
     * @return El nombre del paquete (String) de la app en primer plano, o null si no se puede obtener.
     */
    private fun getForegroundApp(): String? {
        // --- INICIO DEL CÓDIGO SIMULADO DE ANDROID ---
        /*
        // Necesitamos el contexto para obtener el servicio del sistema.
        val usageStatsManager = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val time = System.currentTimeMillis()

        // Consultamos los eventos de uso de los últimos 10 segundos. Un intervalo más corto es más eficiente.
        val usageEvents = usageStatsManager.queryEvents(time - 1000 * 10, time)
        val event = UsageEvents.Event()
        var latestEvent: UsageEvents.Event? = null

        while (usageEvents.hasNextEvent()) {
            usageEvents.getNextEvent(event)
            // Buscamos el último evento de una app que pasó a primer plano.
            if (event.eventType == UsageEvents.Event.MOVE_TO_FOREGROUND) {
                if (latestEvent == null || event.timeStamp > latestEvent.timeStamp) {
                    latestEvent = event
                }
            }
        }
        return latestEvent?.packageName
        */
        // --- FIN DEL CÓDIGO SIMULADO DE ANDROID ---

        // Para la simulación, alternamos entre una app permitida y una bloqueada para poder probar la lógica.
        println("Revisando app en primer plano (simulado)...")
        if (System.currentTimeMillis() % 20000 < 10000) {
            return "com.instagram.android" // App bloqueada de ejemplo
        } else {
            return "com.android.chrome" // App permitida de ejemplo
        }
    }

    // override fun onBind(intent: Intent?): IBinder? {
    //     // No necesitamos enlazar este servicio, así que devolvemos null.
    //     return null
    // }
}
