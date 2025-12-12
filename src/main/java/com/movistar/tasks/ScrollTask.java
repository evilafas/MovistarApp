package com.movistar.tasks;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;

public class ScrollTask implements Task {

    private final int nivelDesplazamiento; // Nivel de desplazamiento (1 a 10)

    public ScrollTask(int nivelDesplazamiento) {
        this.nivelDesplazamiento = nivelDesplazamiento;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        AppiumDriver driver = (AppiumDriver) ThucydidesWebDriverSupport.getDriver();

        // Definir el número de desplazamientos basado en el nivel proporcionado
        int numeroDesplazamientos = nivelDesplazamiento * 10; // Ejemplo: 10 desplazamientos para nivel 10

        for (int i = 0; i < numeroDesplazamientos; i++) {
            // Obtener el tamaño de la pantalla
            Dimension tamañoPantalla = driver.manage().window().getSize();

            // Coordenadas iniciales y finales para el gesto de scroll
            int inicioX = tamañoPantalla.width / 2;
            int inicioY = (int) (tamañoPantalla.height * 0.8); // Parte inferior
            int finY = (int) (tamañoPantalla.height * 0.2);    // Parte superior

            // Ejecutar el gesto de desplazamiento
            new TouchAction<>(driver)
                    .press(PointOption.point(inicioX, inicioY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
                    .moveTo(PointOption.point(inicioX, finY))
                    .release()
                    .perform();

            // Salir si se llega al final
            if (!puedeSeguirDesplazándose(driver)) {
                break;
            }
        }
    }

    // Método para verificar si se puede seguir desplazando
    private boolean puedeSeguirDesplazándose(AppiumDriver driver) {
        try {
            return (boolean) ((JavascriptExecutor) driver)
                    .executeScript("return document.documentElement.scrollHeight > document.documentElement.scrollTop + window.innerHeight;");
        } catch (Exception e) {
            return false; // Asumir que no se puede seguir desplazando si falla la verificación
        }
    }

    // Método estático para usar el Task
    public static ScrollTask hastaNivel(int nivel) {
        return Tasks.instrumented(ScrollTask.class, nivel);
    }
}
