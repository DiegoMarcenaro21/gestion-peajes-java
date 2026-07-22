package oblig.diseno.diemau.peajes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import oblig.diseno.diemau.peajes.modelo.DatosPrueba;

@SpringBootApplication
public class PeajesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeajesApplication.class, args);
		DatosPrueba.cargar();
	}

}
