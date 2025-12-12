package com.movistar.UI;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class PortabilityUI {

    public static final Target HEADER_PORTABILIDAD = Target.the("Header menu portabilidad").located(By.xpath("//android.view.View[@text='Portabilidad']"));
    public static final Target BTN_CONSULTA_ESTADO = Target.the("Botón de consulta estado de portabilidad").located(By.xpath("//android.view.View[@text='Consulta el estado de tu portabilidad']"));

    public static final Target BTN_SEGUIMIENTO_SIM = Target.the("Botón de seguimiento SIM").located(By.xpath("//android.view.View[@text='Haz seguimiento de la llegada de tu SIM']"));

    public static final Target BTN_PASA_TU_LINEA = Target.the("Botón de pasa tu linea móvil a movistar").located(By.xpath("//android.view.View[@text='Pasa tu linea móvil a Movistar']"));
}
