package com.movistar.stepDefinitions;
import com.movistar.driver.AppiumAndroidDriver;
import com.movistar.tasks.*;
import cucumber.api.DataTable;
import cucumber.api.java.Before;
import cucumber.api.java.en.*;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static com.movistar.UI.HelpMenu.*;
import static com.movistar.UI.PortabilityUI.*;
import static com.movistar.UI.PublicSitePageUI.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class LoginStepDefinitions {

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Usuario").can(BrowseTheWeb.with(AppiumAndroidDriver.getDriver()));
    }

    private String extraerTextoEntreComillas(String texto) {
        Pattern pattern = Pattern.compile("\"(.*?)\"");
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find()) {
            return matcher.group(1); // Devuelve el texto entre comillas
        }
        return ""; // Retorna vacío si no hay comillas
    }

    private void verificarYActivarApp() {
        if (AppiumAndroidDriver.getDriver().getSessionId() == null) {
            AppiumAndroidDriver.reiniciarAplicacion();
        } else {
            AppiumAndroidDriver.getDriver().activateApp("movistar.android.app");
        }
        theActorInTheSpotlight().can(BrowseTheWeb.with(AppiumAndroidDriver.getDriver()));
    }

    private void clicConEspera(Target elemento, int tiempoEspera) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(elemento, isVisible()).forNoMoreThan(tiempoEspera).seconds(),
                Click.on(elemento)
        );
    }

    @Given("^que estoy en la aplicación Mi Movistar$")
    public void queEstoyEnLaAplicaciónMiMovistar() {
    }

    @Given("^el usuario hace clic en el botón de inicio de sesión$")
    public void elUsuarioHaceClicEnElBotónDeInicioDeSesión() {
        try {
            Thread.sleep(3000);
            clicConEspera(BTN_INICIAR_SESION, 10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    @Then("^se mostrará la página de inicio de sesión$")
    public void seMostraráLaPáginaDeInicioDeSesión() {
        theActorInTheSpotlight().attemptsTo(ValidateLoginTask.go());
    }

    @When("^selecciono el elemento Paquetes Prepago$")
    public void seleccionoElElementoPaquetesPrepago() {
        verificarYActivarApp();
        clicConEspera(BANNER_PAQUETES_PREPAGO, 10);
    }

    @Then("^debería ser redirigido a \"([^\"]*)\"$")
    public void deberíaSerRedirigidoA(String urlEsperada) {
        theActorInTheSpotlight().attemptsTo(ValidateUrl.withExpectedUrl(urlEsperada));

    }

    @When("^selecciono el elemento Registra tu IMEI$")
    public void seleccionoElElementoRegistraTuIMEI() {
        verificarYActivarApp();
        clicConEspera(BTN_REGISTRA_IMEI, 20);
    }

    @When("^selecciono el elemento Nueva SIM$")
    public void seleccionoElElementoNuevaSIM() {
        verificarYActivarApp();
        clicConEspera(BTN_NUEVA_SIM, 20);
    }

    @When("^selecciono el elemento Ayuda$")
    public void seleccionoElElementoAyuda() {
        verificarYActivarApp();
        clicConEspera(BTN_AYUDA, 10);
    }

    @Then("^se debería mostrar la pantalla de Ayuda$")
    public void seDeberíaMostrarLaPantallaDeAyuda() {
        theActorInTheSpotlight().attemptsTo(
                ValidarTextoElemento.porElemento(OPTION_WELLCOME_MI_MOVISTAR, "Bienvenido a la App Mi Movistar")
        );

    }

    @When("^selecciono la opcion Bienvenido App Mi Movistar$")
    public void seleccionoLaOpcionBienvenidoAppMiMovistar() {
        clicConEspera(BTN_AYUDA, 20);
        clicConEspera(OPTION_WELLCOME_MI_MOVISTAR, 10);
    }

    @Then("^se redirigira al video de youtube con descripcion \"([^\"]*)\"$")
    public void seRedirigiraAlVideoDeYoutubeConDescripcion(String descripcion) {
        theActorInTheSpotlight().attemptsTo(
                ValidarVideoEnAppYoutube.matches(descripcion)
        );
    }


    @When("^selecciono la opcion Acceso a mis cuentas$")
    public void seleccionoLaOpcionAccesoAMisCuentas() {
        clicConEspera(BTN_AYUDA, 20);
        clicConEspera(OPTION_ACCSSES_TO_MY_ACCOUNTS, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(ScrollTask.hastaNivel(10));

    }


    @Then("^al seleccionar se deberan desplegar las siguientes opciones:$")
    public void alSeleccionarSeDeberanDesplegarLasSiguientesOpciones(DataTable dataTable) {
        List<Map<String, String>> opciones = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> opcion : opciones) {
            // Obtener la opción y el comportamiento esperado
            String textoOpcion = opcion.get("Opciones");
            String textoEsperado = opcion.get("Titulo esperado");

            System.out.println(textoOpcion);
            System.out.println(textoEsperado);
            // Localizar la opción del menú desplegable
            Target opcionMenu = Target.the("Opción del menú")
                    .located(By.xpath("//android.view.View[@text='" + textoOpcion + "']"));
            System.out.println(opcionMenu.getName());
            // Esperar a que la opción sea visible y hacer clic
            clicConEspera(opcionMenu, 10);
            OnStage.theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(TITULOS_ACCESO_MIS_CUENTAS, isVisible()).forNoMoreThan(10).seconds()
            );
            ValidarTextoElemento.porElemento(TITULOS_ACCESO_MIS_CUENTAS, textoEsperado);
            AppiumAndroidDriver.getDriver().navigate().back();


        }
    }


    @When("^selecciono la opcion Soporte Aplicacion Mi Movistar$")
    public void seleccionoLaOpcionSoporteAplicacionMiMovistar() {
        clicConEspera(BTN_AYUDA, 20);
        clicConEspera(OPTION_SUPPORT_APP, 10);
    }

    @Then("^Se mostrará la pantalla de ¿Como te podemos ayudar\\?$")
    public void seMostraráLaPantallaDeComoTePodemosAyudar() {
        ValidarTextoElemento.porElemento(TITULO_SOPORTE_APP, "¿Cómo te podemos ayudar?");
    }


    @When("^Selecciono la opcion de Soporte tecnico de Wifi, Internet, televosion o linea fija\\.$")
    public void seleccionoLaOpcionDeSoporteTecnicoDeWifiInternetTelevosionOLineaFija() {
        clicConEspera(BTN_AYUDA, 20);
        clicConEspera(OPTION_SUPPORT_WIFI, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(ScrollTask.hastaNivel(10));
    }

    @Then("^Se desplegaran las siguientes opciones:$")
    public void seDesplegaranLasSiguientesOpciones(DataTable dataTable) {
        // Convertir el DataTable en una lista de mapas
        List<Map<String, String>> opciones = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> opcion : opciones) {
            // Obtener el texto de la opción y el comportamiento esperado
            String textoOpcion = opcion.get("Opciones");
            String comportamientoEsperado = opcion.get("Comportamiento Esperado");
            System.out.println("Opcion: " + textoOpcion);

            // Localizar y hacer clic en la opción
            Target opcionMenu = Target.the("Opción del menú")
                    .locatedBy("//android.view.View[contains(@text, '" + textoOpcion + "')]");
            OnStage.theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(opcionMenu, isVisible()).forNoMoreThan(20).seconds(),
                    Click.on(opcionMenu)
            );

            // Identificar el tipo de comportamiento esperado
            if (comportamientoEsperado.contains("youtube")) {
                String descripcionVideo = extraerTextoEntreComillas(comportamientoEsperado);
                System.out.println("YT: " + descripcionVideo);
                OnStage.theActorInTheSpotlight().attemptsTo(
                        ValidarVideoEnAppYoutube.matches(descripcionVideo)
                );
            } else if (comportamientoEsperado.contains("enlace")) {
                String enlace = extraerTextoEntreComillas(comportamientoEsperado);
                System.out.println("ENLACE: " + enlace);
                OnStage.theActorInTheSpotlight().attemptsTo(
                        ValidateUrl.withExpectedUrl(enlace)
                );
            } else if (comportamientoEsperado.contains("pantalla")) {
                OnStage.theActorInTheSpotlight().attemptsTo(
                        ValidarTextoElemento.porElemento(opcionMenu, textoOpcion)
                );
            }

            // Intentar volver hasta la pantalla principal presionando atrás varias veces si hace falta
            int maxIntentos = 5;
            int intentos = 0;
            while (!TITULO_MENU_AYUDA.resolveFor(OnStage.theActorInTheSpotlight()).isVisible()
                    && intentos < maxIntentos) {
                AppiumAndroidDriver.getDriver().navigate().back();
                // Agregamos una pequeña espera opcional entre intentos (por ejemplo, 1 segundo)
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // Manejo de la excepción si lo requieres
                }
                intentos++;
                System.out.println("Intento de regresar a la app #" + intentos);
            }
        }
    }


    @When("^Selecciono la opcion de Servicio al Cliente\\.$")
    public void seleccionoLaOpcionDeServicioAlCliente() {
        clicConEspera(BTN_AYUDA, 10);
        clicConEspera(OPTION_CUSTOMER_SERVICE, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
    }


    @When("^Selecciono la opcion de Contrata productos y servicios\\.$")
    public void seleccionoLaOpcionDeContrataProductosYServicios() {
        clicConEspera(BTN_AYUDA, 10);
        clicConEspera(OPTION_HIRE_PRODUCTS, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
    }

    @When("^selecciono el elemento Portabilidad$")
    public void seleccionoElElementoPortabilidad() {
        clicConEspera(BTN_PORTABILIDAD, 20);
    }

    @Then("^se debería mostrar la pantalla de Portabilidad$")
    public void seDeberíaMostrarLaPantallaDePortabilidad() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(HEADER_PORTABILIDAD, isVisible()).forNoMoreThan(20).seconds(),
                ValidarTextoElemento.porElemento(HEADER_PORTABILIDAD, "Portabilidad")
        );
    }

    @When("^selecciono la opción Consulta el estado de tu portabilidad$")
    public void seleccionoLaOpciónConsultaElEstadoDeTuPortabilidad() {
        clicConEspera(BTN_CONSULTA_ESTADO, 10);
    }

    @When("^selecciono la opción Haz seguimiento de la llegada de tu SIM$")
    public void seleccionoLaOpciónHazSeguimientoDeLaLlegadaDeTuSIM() {
        clicConEspera(BTN_PORTABILIDAD, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(HEADER_PORTABILIDAD, isVisible()).forNoMoreThan(20).seconds()
        );
        clicConEspera(BTN_SEGUIMIENTO_SIM, 10);
    }

    @When("^selecciono la opción Pasa tu línea móvil a Movistar$")
    public void seleccionoLaOpciónPasaTuLíneaMóvilAMovistar() {
        clicConEspera(BTN_PORTABILIDAD, 10);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(HEADER_PORTABILIDAD, isVisible()).forNoMoreThan(20).seconds()
        );
        clicConEspera(BTN_PASA_TU_LINEA, 10);
    }

    @When("^selecciono el elemento Recarga tu paquete$")
    public void seleccionoElElementoRecargaTuPaquete() {
        clicConEspera(BTN_RECARGA_TU_PAQUETE, 20);
    }

    @Then("^se debería mostrar la pantalla de Recarga tu paquete$")
    public void seDeberíaMostrarLaPantallaDeRecargaTuPaquete() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ValidarTextoElemento.porElemento(TITULO_RECARGA_TU_PAQUETE, "Recarga en línea tu Movistar Prepago")
        );
    }
    @When("^selecciono el slide ver plan$")
    public void seleccionoElSlideVerPlan(){
        clicConEspera(SLIDE_PLAN,10);
    }

    @When("selecciono el slide conocer privilegios")
    public void seleccionoElSlideConocerPrivilegios(){
        clicConEspera(SLIDE_PRIVILEGIOS_HOGAR_POSPAGO, 10);
    }

    @When("selecciono el slide Datos3x1")
    public void seleccionoElSlideDatos3x1(){
        clicConEspera(SLIDE_RECARGA_TU_PAQUETE,10);
    }



    @When("^selecciono el elemento Términos y condiciones$")
    public void seleccionoElElementoTérminosYCondiciones() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
        clicConEspera(BTN_TERM_COND,10);
    }

    @Then("^se debería mostrar la pantalla de Términos y condiciones$")
    public void seDeberíaMostrarLaPantallaDeTérminosYCondiciones() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ValidarTextoElemento.porElemento(TITULO_MENU_TERM_COND,"Términos y condiciones")
        );
    }

    @When("^selecciono el elemento Agendar cita en Centro de Experiencia$")
    public void seleccionoElElementoAgendarCitaEnCentroDeExperiencia() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
        clicConEspera(BTN_CITA_CENTRO_EXP,10);
    }

    @Then("^se debería mostrar la tarjeta de Agendar cita en Centro de Experiencia$")
    public void seDeberíaMostrarLaTarjetaDeAgendarCitaEnCentroDeExperiencia() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ValidarTextoElemento.porElemento(BTN_AGENDAR_CITA, "Agendar cita")
        );

    }

    @When("^selecciono el elemento Rastrea tu instalación$")
    public void seleccionoElElementoRastreaTuInstalación() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            ScrollTask.hastaNivel(10)
        );
        clicConEspera(BTN_RASTREA_INSTALACION, 10);
    }

    @Then("^se debería mostrar la pantalla de Rastrea tu instalacion$")
    public void seDeberíaMostrarLaPantallaDeRastreaTuInstalacion() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ValidarTextoElemento.porElemento(TITULO_RASTREAR_INSTALACION, "Sigue el estado de tu solicitud")
        );
    }

    @When("^selecciono el elemento Guia bot$")
    public void seleccionoElElementoGuiaBot() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
        clicConEspera(BTN_GUIA_BOT, 10);
    }


    @When("^selecciono el elemento Paga tu factura$")
    public void seleccionoElElementoPagaTuFactura() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ScrollTask.hastaNivel(10)
        );
        clicConEspera(BTN_PAGA_TU_FACTURA, 10);
    }

}
