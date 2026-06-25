package pqt;

public class RandomMortifagoFactory implements PersonajeFactory{
	public Personaje crearPersonaje() {
		// Acá va la lógica de los randoms pero retorno Seguidor para que compile
		return new Seguidor();
	}
}
