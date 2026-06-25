package pqt;

public class RandomMagoFactory implements PersonajeFactory {
	public Personaje crearPersonaje() {
		// Acá va la lógica de los randoms pero retorno profesor para que compile
		return new Profesor();
	}

}
