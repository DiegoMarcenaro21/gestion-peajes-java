package oblig.diseno.diemau.peajes.controlador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import oblig.diseno.diemau.peajes.modelo.Administrador;
import oblig.diseno.diemau.peajes.modelo.Fachada;
import oblig.diseno.diemau.peajes.modelo.PeajeException;
import oblig.diseno.diemau.peajes.modelo.Propietario;

@RestController
@RequestMapping("/acceso")
public class LoginController {

    @PostMapping("/loginAdmin")
    public List<Respuesta> loginAdministrador(HttpSession sesionHttp, @RequestParam String cedula,
            @RequestParam String contrasena) {
        try {

            Administrador adminEnSesion = (Administrador) sesionHttp.getAttribute("Admin");
            if (adminEnSesion != null) {
                return Respuesta.lista(new Respuesta("loginError", "Ud. ya está logueado."));
            }

            Administrador a = Fachada.getInstancia().logInAdministrador(cedula, contrasena);

            logoutAdmin(sesionHttp);

            sesionHttp.setAttribute("Admin", a);
            return Respuesta.lista(new Respuesta("loginExitoso", "menu.html"));

        } catch (PeajeException e) {
            return Respuesta.lista(new Respuesta("loginError", e.getMessage()));
        }

    }

    @PostMapping("/loginPropietario")
    public List<Respuesta> loginPropietario(HttpSession sesionHttp, @RequestParam String cedula,
            @RequestParam String contrasena) {
        try {

            Propietario p = Fachada.getInstancia().logInPropietario(cedula, contrasena);

            logoutPropietario(sesionHttp);

            sesionHttp.setAttribute("Propietario", p);
            return Respuesta.lista(new Respuesta("loginExitoso", "tableroPropietario.html"));
        } catch (PeajeException e) {
            return Respuesta.lista(new Respuesta("loginError", e.getMessage()));
        }
    }

    @PostMapping("/logoutAdmin")
    public List<Respuesta> logoutAdmin(HttpSession sesionHttp) throws PeajeException {
        Administrador administrador = (Administrador) sesionHttp.getAttribute("Admin");

        if (administrador != null) {
            Fachada.getInstancia().logOutAdministrador(administrador);
            sesionHttp.removeAttribute("Admin");

        }

        return Respuesta.lista(new Respuesta("paginaLogin", "login-admin.html"));

    }

    @PostMapping("/logoutPropietario")
    public List<Respuesta> logoutPropietario(HttpSession sesionHttp) throws PeajeException {
        Propietario propietario = (Propietario) sesionHttp.getAttribute("Propietario");

        if (propietario != null) {
            Fachada.getInstancia().logOutPropietario(propietario);
            sesionHttp.removeAttribute("Propietario");

        }
        return Respuesta.lista(new Respuesta("paginaLogin", "login-propietario.html"));

    }
}
