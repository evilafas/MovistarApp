package com.movistar.UI;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HelpMenu {

    public static final Target TITULO_MENU_AYUDA = Target.the("Titulo del menu de ayuda").located(By.xpath("//*[@text='¿Necesitas ayuda?']"));
    public static final Target OPTION_WELLCOME_MI_MOVISTAR = Target.the("Opcion de Bienvenido a Mi Movistar").located(By.xpath("//*[@text='Bienvenido a la App Mi Movistar']"));

    public static final Target OPTION_ACCSSES_TO_MY_ACCOUNTS = Target.the("Opcion de Acceso a mis cuentas").located(By.xpath("//*[@text='Acceso a mis cuentas']"));

    public static final Target OPTION_SUPPORT_APP = Target.the("Opcion de Soporte Aplicacion Mi Movistar").located(By.xpath("//*[@text='Soporte Aplicación Mi Movistar']"));

    public static final Target TITULOS_ACCESO_MIS_CUENTAS = Target.the("Titulos del menu desplegable de acceso a mis cuentas del menu de ayuda").located(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.webkit.WebView/android.webkit.WebView/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View"));

    public static final Target TITULO_SOPORTE_APP = Target.the("Titulo del menu de soporte aplicacion").located(By.xpath("//*[@text='¿Cómo te podemos ayudar?']"));
    public static final Target OPTION_SUPPORT_WIFI = Target.the("Opcion de Soporte técnico de Wifi, Internet, etc").located(By.xpath("//*[@resource-id='modal-father']/android.app.Dialog/android.view.View/android.view.View[2]/android.view.View/android.view.View[2]/android.view.View[10]/android.view.View/android.view.View"));

    public static final Target OPTION_CUSTOMER_SERVICE = Target.the("Opcion de Servicio al cliente").located(By.xpath("//*[@text='Servicio al Cliente']"));

    public static final Target OPTION_HIRE_PRODUCTS = Target.the("Opcion de Contrata productos y servicios").located(By.xpath("//*[@text='Contrata productos y servicios']"));


}
