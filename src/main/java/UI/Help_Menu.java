package UI;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Help_Menu {

    public static final Target TITULO = Target.the("titulo")
            .located(By.xpath("//*"));
    public static final Target Option_wellcome_mi_movistar =
            Target.the("opcion bienvenida")
                    .located(By.xpath("//*[@text='Bienvenido a la app mi movistar']"));

    public static final Target OPTION_ACCESO =
            Target.the("opcion")
                    .located(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout"));

    public static final Target OPTION_ACCESO_DUPLICADO =
            Target.the("opcion acceso duplicada")
                    .located(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout"));

    public static final Target soporteApp =
            Target.the("Support")
                    .located(By.xpath("//*[@text='Soporte Aplicación Mi Movistar']"));

    public static final Target TITULOS =
            Target.the("titulos")
                    .located(By.xpath(
                            "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout" +
                                    "/android.widget.LinearLayout/android.widget.FrameLayout/android.webkit.WebView" +
                                    "/android.webkit.WebView/android.view.View/android.view.View/android.view.View[1]" +
                                    "/android.view.View/android.view.View/android.view.View/android.view.View" +
                                    "/android.view.View[2]/android.view.View/android.view.View"
                    ));

    public static final Target OPTION_WIFI =
            Target.the("wifi")
                    .located(By.xpath("(//android.view.View)[10]"));

    public static final Target OPTION_1 =
            Target.the("opcion 1")
                    .located(By.xpath("//*[@text='Servicio al Cliente']"));

    public static final Target CUSTOMER_SERVICE =
            Target.the("customer service option")
                    .located(By.xpath("//*[@text='Servicio al Cliente']"));

    public static final Target contratar =
            Target.the("contrata")
                    .located(By.xpath("//*[@text='Contrata productos y servicios']"));

}
