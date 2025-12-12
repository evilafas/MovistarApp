package com.movistar.tasks;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.movistar.UI.PublicSitePageUI.*;

public class ValidateLoginTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_OPCION_USUARIO_CONTRASEÑA, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(BTN_OPCION_LINEA_MOVIL, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );

        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(
                        WebElementQuestion.the(BTN_OPCION_USUARIO_CONTRASEÑA),
                        WebElementStateMatchers.containsText("Con usuario y contraseña")
                ),
                GivenWhenThen.seeThat(
                        WebElementQuestion.the(BTN_OPCION_LINEA_MOVIL),
                        WebElementStateMatchers.containsText("Con una línea móvil")
                )
        );

    }

    public static Performable go() {
        return Instrumented.instanceOf(ValidateLoginTask.class).withProperties();
    }
}
