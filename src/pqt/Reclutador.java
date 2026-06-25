package pqt;

public class Reclutador {
	private static PersonajeFactory magoFactory = new RandomMagoFactory();
	private static PersonajeFactory mortifagoFactory = new RandomMortifagoFactory();
	
	public static Personaje crearMago() {
		return magoFactory.crearPersonaje();
	}
	
	public static Personaje crearMortifago() {
		return mortifagoFactory.crearPersonaje();
	}
}
