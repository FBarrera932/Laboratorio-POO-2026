
public abstract class Satelite {
	private MetodoPropulsion metodoPropulsion;
	private int cantidadAntenas;
	private Long cargaActual;
	private final Long cargaMinima = 2000000000l;
	private final Long cargaMaxima = 6000000000l;
	private PanelSolar panelsolar;
	private int x;
	private int y;
	private int z;
	
	private int masa; //calculada por atributos
	
	public Satelite(MetodoPropulsion metodoPropulsion, int cantidadAntenas, Long cargaActual,
			PanelSolar panelsolar, int x, int y, int z) {
		this.metodoPropulsion = metodoPropulsion;
		this.cantidadAntenas = cantidadAntenas;
		this.cargaActual = cargaActual;
		this.panelsolar = panelsolar;
		this.x = x;
		this.y = y;
		this.z = z;
	}
	
	private int calcularMasa(){
		return(500 + (20*getCantidadAntenas()) + 600);
	}
	
	public boolean hibernando(){
		if(getCargaActual() == (getCargaActual()/0.10)){
			return true;
		}
		else{
			return false;
		}
		
	}
	public int getCantidadAntenas() {
		return cantidadAntenas;
	}

	public void setCantidadAntenas(int cantidadAntenas) {
		this.cantidadAntenas = cantidadAntenas;
	}

	public abstract float cargarCelulasDeEnergia();
//me fui a cagar
	//DUDAZA. Como hago para manejarme con la carga max y min en la hibernacion?
	//Yo pensaba en dejar solamente carga y sacar el max y min

	public PanelSolar getPanelsolar() {
		return panelsolar;
	}


	public void setPanelsolar(PanelSolar panelsolar) {
		this.panelsolar = panelsolar;
	}


	public Long getCargaActual() {
		return cargaActual;
	}


	public void setCargaActual(Long cargaActual) {
		this.cargaActual = cargaActual;
	}


	public int getZ() {
		return z;
	}


	public void setZ(int z) {
		this.z = z;
	}	
}
