public class BloqueMinecraft {
	private String textura;
	private int resistencia;
	private int dureza;
	private int posicionX;
	private int posicionY;
	private int posicionZ;
	
	public BloqueMinecraft(String text, int res, int dur, int posX, int posY, int posZ) {
		
		textura = text;
		resistencia = res;
		dureza = dur;
		posicionX = posX;
		posicionY = posY;
		posicionZ = posZ;

	}

	public void golpeRecibido() {
		resistencia -= 1;
	}
	
	public void mostrarInfo() {
		System.out.println("Textura: " + textura);
		System.out.println("Resistencia: " + resistencia);
		System.out.println("Dureza: " + dureza);
		System.out.println("Posición X: " + posicionX);
		System.out.println("Posición Y: " + posicionY);
		System.out.println("Posición Z: " + posicionZ);
	}
	
	public int calcularDificultadRotura() {
		int dificultad = resistencia * dureza;
		return dificultad;
	}


	public static void main(String[] args) {
		BloqueMinecraft bloque1 = new BloqueMinecraft("Madera", 10, 5, 107, 210, 60);
		bloque1.mostrarInfo();
		bloque1.golpeRecibido();
		bloque1.calcularDificultadRotura();
		bloque1.mostrarInfo();
		
		BloqueMinecraft bloque2 = new BloqueMinecraft("Diamante", 40, 35, 50, 100, 11);
		bloque2.mostrarInfo();
		bloque2.golpeRecibido();
		bloque2.calcularDificultadRotura();
		bloque2.mostrarInfo();
		
		BloqueMinecraft bloque3 = new BloqueMinecraft("Obsidiana", 1200, 45, 200, 300, 10);
		bloque3.mostrarInfo();
		bloque3.golpeRecibido();
		bloque3.calcularDificultadRotura();
		bloque3.mostrarInfo();
		
	}
}