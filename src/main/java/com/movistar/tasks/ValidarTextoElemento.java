package com.movistar.tasks;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import org.openqa.selenium.WebElement;


public class ValidarTextoElemento implements Task {

    private final Target elemento;
    private final String textoEsperado;

    public ValidarTextoElemento(Target elemento, String textoEsperado) {
        this.elemento = elemento;
        this.textoEsperado = textoEsperado;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Esperar hasta que el elemento sea visible
        actor.attemptsTo(
                WaitUntil.the(elemento, isVisible()).forNoMoreThan(10).seconds()
        );

        // Resolver el elemento con el actor
        WebElement webElement = elemento.resolveFor(actor);
        String textoElemento = webElement.getText();

        // Validar el texto del elemento
        assertThat("El texto no coincide", textoElemento, equalTo(textoEsperado));
    }

    public static ValidarTextoElemento porElemento(Target elemento, String textoEsperado) {
        return new ValidarTextoElemento(elemento, textoEsperado);
    }
}

