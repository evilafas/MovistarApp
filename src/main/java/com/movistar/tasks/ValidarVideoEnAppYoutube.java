package com.movistar.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class ValidarVideoEnAppYoutube implements Task {

    private final String expectedText;

    public ValidarVideoEnAppYoutube(String expectedText) {
        this.expectedText = expectedText;
    }

    public static ValidarVideoEnAppYoutube matches(String expectedText) {
        return new ValidarVideoEnAppYoutube(expectedText);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Target para el video minimizado
        Target selectorVideoMinimizado = Target.the("Selector video minimizado")
                .located(By.id("com.google.android.youtube:id/floaty_subtitle_text"));

        if (selectorVideoMinimizado.resolveFor(actor).isVisible()) {
            actor.attemptsTo(Click.on(selectorVideoMinimizado));
        }

        // Target para el título del video en la lista
        Target selectorTituloVideo = Target.the("YouTube video title")
                .located(By.xpath("//android.support.v7.widget.RecyclerView[@resource-id='com.google.android.youtube:id/watch_list']/android.view.ViewGroup[1]"));

        // Target dinámico para la descripción del video, basado en el texto esperado
        Target descripcionVideo = Target.the("Descripcion del video")
                .located(By.xpath("//android.widget.TextView[contains(@text, '" + expectedText + "')]"));

        // Realizar las acciones y validaciones
        actor.attemptsTo(
                // Esperar que el título del video sea visible y hacer clic
                WaitUntil.the(selectorTituloVideo, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(selectorTituloVideo),

                // Esperar que la descripción sea visible
                WaitUntil.the(descripcionVideo, isVisible()).forNoMoreThan(10).seconds()
        );

        // Validar que el elemento con el texto dinámico es visible
        boolean isDescriptionVisible = descripcionVideo.resolveFor(actor).isVisible();
        assertThat("El texto esperado no fue encontrado en la descripción del video", isDescriptionVisible, equalTo(true));
    }
}
