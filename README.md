# CiberEnvíos — Pruebas de Software (EF)

Pruebas funcionales de CiberEnvíos con Appium, Serenity BDD, Screenplay y Cucumber. El APK está incluido en [src/test/resources/apps](src/test/resources/apps). La prueba de rendimiento de QuickPizza y sus resultados están en [jmeter](jmeter).

## Preparar el entorno Android

- JDK 21 y Maven. En IntelliJ IDEA, abre la carpeta que contiene el `pom.xml` como proyecto Maven y selecciona JDK 21 como **Project SDK** y como **JRE** del ejecutor de Maven.
- Android SDK con Platform-Tools y un emulador Android. Define `ANDROID_HOME` con la ruta del SDK.
- Appium con el controlador `uiautomator2`. El comando `appium driver doctor uiautomator2` comprueba la configuración.

Enciende un solo emulador y espera a que Android termine de arrancar. `adb devices` debe mostrarlo con estado `device`. El proyecto usa `emulator-5554` en [serenity.conf](src/test/resources/serenity.conf). Si tu emulador muestra otro identificador, ajusta `deviceName` en ese archivo.

Deja Appium activo en una terminal durante las pruebas:

```bash
appium --address 127.0.0.1 --port 4723
```

## Ejecutar las pruebas

Desde la carpeta del `pom.xml`, ejecuta:

```bash
mvn clean verify
```

En IntelliJ también puedes abrir **Maven → Execute Maven Goal** y escribir `clean verify`. El resultado esperado es **10 pruebas aprobadas**. Abre [target/site/serenity/index.html](target/site/serenity/index.html) después de la ejecución para consultar el reporte.

| Etiqueta | Escenarios |
|---|---|
| `@inicio` | El escenario base verifica que la app abre en el login. |
| `@login` | Inicio de sesión de Ana y validaciones de credenciales. |
| `@envios` | Registro a domicilio, constancia por S/ 33.30, rastreo por el código generado y mapa. |
| `@anulacion` | Anulación exitosa y validación de los envíos que no se pueden anular. |

Para correr una sola etiqueta, cambia `@inicio` en este ejemplo:

```bash
mvn clean verify "-Dcucumber.filter.tags=@inicio"
```

Los escenarios están en [src/test/resources/features](src/test/resources/features). Las tareas, preguntas, interacciones, localizadores y definiciones de pasos están en el paquete `pe.edu.cibertec.ciberenvios.screenplay`.

## Revisar la prueba de rendimiento

Abre [quickpizza-quotes.jmx](jmeter/quickpizza-quotes.jmx) en **Apache JMeter 5.6.3**. En el árbol del plan, selecciona **Summary Report** y carga [resultados.jtl](jmeter/resultados.jtl) con **Browse…**. La evidencia de esa ejecución está en [summary-report.png](jmeter/summary-report.png) y [resultados.txt](jmeter/resultados.txt).

El plan usa 10 usuarios con un ramp-up de 10 segundos y 5 repeticiones por usuario. La ejecución guardada contiene 50 peticiones, con una media de 181,42 ms y 0 % de errores. Los tiempos de una nueva ejecución pueden variar.

## Si la suite no arranca

| Mensaje o síntoma | Qué revisar |
|---|---|
| `Connection refused` en el puerto 4723 | Comprueba que Appium siga activo y escuche en ese puerto. |
| El emulador aparece como `offline` | Espera a que termine de arrancar y vuelve a ejecutar `adb devices`. |
| Una sesión de Appium reemplaza a otra | Ejecuta una sola suite a la vez en el mismo emulador. |
| Maven indica que no admite Java 21 | Revisa el JDK que usa Maven con `mvn -version` o la configuración del ejecutor Maven de IntelliJ. |
