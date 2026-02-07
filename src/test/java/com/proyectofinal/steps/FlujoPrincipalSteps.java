package com.proyectofinal.steps;

import com.proyectofinal.pages.DashboardPage;
import com.proyectofinal.pages.LoginPage;
import com.proyectofinal.pages.PIMPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class FlujoPrincipalSteps {

    private LoginPage loginPage = new LoginPage();
    private DashboardPage dashboardPage = new DashboardPage();
    private PIMPage pimPage = new PIMPage();

    @Given("el usuario navega a la pagina de login")
    public void elUsuarioNavegaALaPaginaDeLogin() {
        loginPage.goTo();
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se encuentra en la página de login");
    }

    @When("el usuario ingresa credenciales validas")
    public void elUsuarioIngresaCredencialesValidas() {
        loginPage.loginAs("Admin", "admin123");
    }

    @Then("el usuario deberia ver el dashboard")
    public void elUsuarioDeberiaVerElDashboard() {
        Assert.assertTrue(dashboardPage.isOnDashboard(), "El dashboard no es visible");
    }

    @Given("el usuario esta logueado en la aplicacion")
    public void elUsuarioEstaLogueadoEnLaAplicacion() {
        loginPage.goTo();
        loginPage.loginAs("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isOnDashboard(), "Login fallido");
    }

    @And("navega al modulo PIM")
    public void navegaAlModuloPIM() {
        dashboardPage.goToPIM();
        Assert.assertTrue(pimPage.isOnPIMPage(), "No se encuentra en la página PIM");
    }

    @When("busca un empleado por nombre")
    public void buscaUnEmpleadoPorNombre() {
        pimPage.searchEmployeeByName("John");
    }

    @Then("deberia ver resultados de la busqueda")
    public void deberiaVerResultadosDeLaBusqueda() {
        Assert.assertTrue(pimPage.hasResults(), "No se encontraron resultados");
    }

    @Then("el usuario cierra sesion correctamente")
    public void elUsuarioCierraSesionCorrectamente() {
        dashboardPage.logout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se volvió a la página de login");
    }
}
