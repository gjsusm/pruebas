package com.example.parentalcontrol

// En un proyecto real, estas importaciones vendrían del SDK de Android.
// import android.os.Bundle
// import androidx.appcompat.app.AppCompatActivity

/**
 * Esta es la Actividad Principal.
 * En una app completa, esta pantalla permitiría a los padres ver el estado
 * y configurar las aplicaciones que quieren bloquear.
 */
// Para manejar la información de las apps de forma ordenada, creamos una data class.
// Representa una única aplicación instalada.
data class AppInfo(val name: String, val packageName: String)

class MainActivity { //}: AppCompatActivity() {
    // override fun onCreate(savedInstanceState: Bundle?) {
    //     super.onCreate(savedInstanceState)
    //     // Aquí se enlazaría el archivo de layout (e.g., setContentView(R.layout.activity_main))
    //     // para mostrar la interfaz de usuario con la lista de apps.
    //
    //     // Ejemplo de cómo se usaría la función:
    //     val installedApps = getInstalledApps()
    //     println("Apps instaladas: $installedApps")
    // }

    /**
     * Obtiene una lista de las aplicaciones instaladas en el dispositivo.
     * En una app real, esto necesitaría el 'context' para acceder al PackageManager de Android.
     * @return Una lista de objetos AppInfo, cada uno representando una app instalada.
     */
    fun getInstalledApps(): List<AppInfo> {
        // --- INICIO DEL CÓDIGO SIMULADO DE ANDROID ---
        /*
        // Se necesita el PackageManager para consultar la información de los paquetes.
        val pm: PackageManager = context.packageManager
        // Obtenemos todas las aplicaciones instaladas.
        val packages = pm.getInstalledApplications(PackageManager.GET_META_DATA)
        val appList = mutableListOf<AppInfo>()

        for (appInfo in packages) {
            // Filtramos para obtener solo apps que el usuario puede lanzar (que tienen un 'intent' de lanzamiento).
            // Esto excluye servicios del sistema y otras apps no visibles.
            if (pm.getLaunchIntentForPackage(appInfo.packageName) != null) {
                val name = appInfo.loadLabel(pm).toString()
                val packageName = appInfo.packageName
                appList.add(AppInfo(name, packageName))
            }
        }
        // Devolvemos la lista ordenada alfabéticamente por nombre.
        return appList.sortedBy { it.name.lowercase() }
        */
        // --- FIN DEL CÓDIGO SIMULADO DE ANDROID ---

        // Como no podemos ejecutar código real de Android, devolvemos una lista de ejemplo para la simulación.
        println("Buscando aplicaciones instaladas (simulado)...")
        return listOf(
            AppInfo("Chrome", "com.android.chrome"),
            AppInfo("YouTube", "com.google.android.youtube"),
            AppInfo("Instagram", "com.instagram.android"),
            AppInfo("TikTok", "com.zhiliaoapp.musically"),
            AppInfo("WhatsApp", "com.whatsapp"),
            AppInfo("Control Parental", "com.example.parentalcontrol") // Nuestra propia app
        ).sortedBy { it.name.lowercase() }
    }
}
