package com.movistar.UI;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PublicSitePageUI {

    public static final Target BTN_INICIAR_SESION = Target.the("Boton Iniciar Sesion")
            .located(By.xpath("//android.widget.Button[@text='Iniciar sesión']"));

    public static final String URL_BARRA_NAVEGADOR = "//*[@resource-id='com.android.chrome:id/url_bar']";

    public static final Target BTN_OPCION_USUARIO_CONTRASEÑA = Target.the("Boton opcion para ingresar con usuario y contraseña").located(By.xpath("//*[@text='Con usuario y contraseña']"));

    public static final Target BTN_OPCION_LINEA_MOVIL = Target.the("Boton opcion para ingresar con usuario y contraseña").located(By.xpath("//*[@text='Con una línea móvil']"));
    public static final Target BANNER_PAQUETES_PREPAGO = Target.the("Banner Prepago paquetes").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.view.View[3]/android.widget.Image"));

    public static final Target BTN_REGISTRA_IMEI = Target.the("Botón registra tu IMEI").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.widget.Button[1]"));

    public static final Target BTN_NUEVA_SIM = Target.the("Botón Nueva SIM").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.widget.Button[2]"));

    public static final Target BTN_AYUDA = Target.the("Botón Ayuda").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.widget.Button[3]"));

    public static final Target BTN_PORTABILIDAD = Target.the("Botón Portabilidad").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.widget.Button[4]"));

    public static final Target TITULO_RECARGA_TU_PAQUETE = Target.the("Titulo para validar la seccion de recarga tu paquete").located(By.xpath("//*[@text='Recarga en línea tu Movistar Prepago']"));
    public static final Target BTN_RECARGA_TU_PAQUETE = Target.the("Botón Recarga tu Paquete").located(By.xpath("//android.view.View[@resource-id='primary-menu']/android.view.View/android.view.View/android.view.View/android.view.View[10]/android.widget.Image"));

    public static final Target SLIDE_PLAN = Target.the("Slide ver plan").located(By.xpath("//android.view.View[@resource-id='slides-public-site-plans']/android.view.View/android.view.View[1]"));

    public static final Target SLIDE_PRIVILEGIOS_HOGAR_POSPAGO = Target.the("Slide Privilegios hogar pospago").located(By.xpath("//android.view.View[@resource-id='slides-public-site-plans']/android.view.View/android.view.View[2]"));

    public static final Target SLIDE_RECARGA_TU_PAQUETE = Target.the("Slide recarga tu paquete").located(By.xpath("//android.view.View[@resource-id='slides-public-site-plans']/android.view.View/android.view.View[3]"));

    public static final Target BTN_TERM_COND = Target.the("Botón de terminos y condiciones").located(By.xpath("(//android.view.View[@resource-id='primary-menu']//android.view.View[7]//android.widget.Button)[1]"));

    public static final  Target TITULO_MENU_TERM_COND = Target.the("Titulo del menu de Terminos y condiciones").located(By.xpath("//*[@text='Términos y condiciones']"));
    public static final Target BTN_CITA_CENTRO_EXP = Target.the("Botón para agendar cita en centro de experiencia").located(By.xpath("(//android.view.View[@resource-id='primary-menu']//android.view.View[7]//android.widget.Button)[2]"));

    public static final Target BTN_AGENDAR_CITA = Target.the("Boton para agendar cita en centro de experiencia").located(By.xpath("//android.widget.Button[@text='Agendar cita']"));
    public static final Target BTN_RASTREA_INSTALACION = Target.the("Botón para rastrear tu instalacion").located(By.xpath("(//android.view.View[@resource-id='primary-menu']//android.view.View[7]//android.widget.Button)[3]"));

    public static final Target TITULO_RASTREAR_INSTALACION = Target.the("Titulo rastrear tu instalacion").located(By.xpath("//android.widget.TextView[@text='Sigue el estado de tu solicitud']"));
    public static final Target BTN_GUIA_BOT = Target.the("Botón para Guia bot").located(By.xpath("(//android.view.View[@resource-id='primary-menu']//android.view.View[7]//android.widget.Button)[4]"));

    public static final Target BTN_PAGA_TU_FACTURA = Target.the("Botón para pagar tu factura").located(By.xpath("(//android.view.View[@resource-id='primary-menu']//android.view.View[7]//android.widget.Button)[5]"));

}
